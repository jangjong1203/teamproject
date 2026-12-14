
package org.example.webui.teamproject_backend.Service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;
import java.util.UUID;

@Service
public class FileUploadService {

    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;

    private static final Set<String> ALLOWED_EXTENSIONS =
            Set.of("jpg", "jpeg", "png", "webp");

    private final Path uploadPath =
            Paths.get("uploads", "posters")
                    .toAbsolutePath()
                    .normalize();

    public String savePoster(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "포스터 파일을 선택해 주세요."
            );
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "파일 크기는 5MB 이하여야 합니다."
            );
        }

        String originalFilename = StringUtils.cleanPath(
                file.getOriginalFilename() == null
                        ? ""
                        : file.getOriginalFilename()
        );

        String extension =
                StringUtils.getFilenameExtension(originalFilename);

        if (extension == null ||
                !ALLOWED_EXTENSIONS.contains(extension.toLowerCase())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "JPG, JPEG, PNG, WEBP 파일만 업로드할 수 있습니다."
            );
        }

        try {
            Files.createDirectories(uploadPath);

            String savedFilename =
                    UUID.randomUUID() + "." + extension.toLowerCase();

            Path targetPath =
                    uploadPath.resolve(savedFilename).normalize();

            if (!targetPath.startsWith(uploadPath)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "잘못된 파일 경로입니다."
                );
            }

            file.transferTo(targetPath);

            return "/uploads/posters/" + savedFilename;

        } catch (IOException e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "포스터 저장에 실패했습니다."
            );
        }
    }
}
