package com.javaCoder.service;
import java.io.IOException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.javaCoder.entity.Biodata;
import com.javaCoder.repository.BiodataRepository;

@Service
public class BiodataService {

    private final BiodataRepository repository;
    private final FileStorageService fileService;

    public BiodataService(BiodataRepository repository,
                          FileStorageService fileService) {
        this.repository = repository;
        this.fileService = fileService;
    }

    // ================= CREATE =================
    public Biodata create(Biodata biodata) {
        return repository.save(biodata);
    }

    // ================= UPDATE ALL FIELDS =================
    public Biodata update(Long id, Biodata updatedData) {
        Biodata existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Biodata not found"));

        existing.setFullName(updatedData.getFullName());
        existing.setAge(updatedData.getAge());
        existing.setGender(updatedData.getGender());
        existing.setEducation(updatedData.getEducation());
        existing.setProfession(updatedData.getProfession());

        existing.setFatherName(updatedData.getFatherName());
        existing.setFatherOccupation(updatedData.getFatherOccupation());
        existing.setMotherName(updatedData.getMotherName());
        existing.setMotherOccupation(updatedData.getMotherOccupation());
        existing.setBrothers(updatedData.getBrothers());
        existing.setSisters(updatedData.getSisters());

        existing.setMobileNumber(updatedData.getMobileNumber());
        existing.setEmail(updatedData.getEmail());
        existing.setAddress(updatedData.getAddress());
        existing.setCity(updatedData.getCity());
        existing.setState(updatedData.getState());

        existing.setExtraFields(updatedData.getExtraFields());

        return repository.save(existing);
    }

    // ================= UPLOAD / CHANGE PHOTO =================
    public Biodata uploadPhoto(Long id, MultipartFile file) throws IOException {
        Biodata biodata = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Biodata not found"));

        // remove old photo
        fileService.deleteFile(biodata.getProfilePhotoPath());

        String fileName = fileService.saveFile(file);
        biodata.setProfilePhotoPath(fileName);

        return repository.save(biodata);
    }

    // ================= DELETE PHOTO =================
    public void deletePhoto(Long id) throws IOException {
        Biodata biodata = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Biodata not found"));

        fileService.deleteFile(biodata.getProfilePhotoPath());
        biodata.setProfilePhotoPath(null);

        repository.save(biodata);
    }
}
