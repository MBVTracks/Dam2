package com.example.hospitalcrud.dao.model;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@XmlRootElement(name = "medRecords")
@XmlAccessorType(XmlAccessType.FIELD)
public class MedRecords {
    @XmlElement(name = "medRecord")
    private List<MedRecord> medRecordList;
}