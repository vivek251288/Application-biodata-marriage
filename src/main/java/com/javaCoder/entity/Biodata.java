package com.javaCoder.entity;

import java.util.Map;

import com.javaCoder.jsonconverter.JsonConverter;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "marriage_biodata")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@EqualsAndHashCode
public class Biodata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ================= BASIC INFO =================
    private String fullName;
    private Integer age;
    private String gender;
    private String dateOfBirth;
    private String complextion; //fair or veryfair
    private String bloodGroup; //A+ O+
    private String height;
    private String caste;
    private String religion;
    private String education;
    private String profession;
    private String company;

    // ================= FAMILY DETAILS =================
    private String fatherName;
    private String fatherOccupation;
    private String motherName;
    private String motherOccupation;
    private Integer brothers;
    private Integer sisters;

    // ================= CONTACT DETAILS =================
    private String mobileNumber;
    private String alternateMobile;
    private String email;
    private String address;
    private String city;
    private String state;
    private String country;
    private String pincode;
    
    // ===== PROFILE PHOTO =====
    private String profilePhotoPath;
    
    // 🔥 Dynamic fields
  //  @Column(columnDefinition = "json")
  //  private String customFields; // stored as JSON string
    
    // ===== DYNAMIC EXTRA FIELDS =====
    @Column(columnDefinition = "jsonb")
    @Convert(converter = JsonConverter.class)
    private Map<String, Object> extraFields;
}
