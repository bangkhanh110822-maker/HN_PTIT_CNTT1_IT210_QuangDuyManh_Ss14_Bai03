package com.example.bai03_ss13.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class PrescriptionAssociationTest {

    @Test
    void addAndRemoveDetailKeepsBidirectionalRelationInSync() {
        Prescription prescription = new Prescription();
        PrescriptionDetail detail = new PrescriptionDetail();

        prescription.addDetail(detail);
        assertEquals(1, prescription.getDetails().size());
        assertSame(prescription, detail.getPrescription());

        prescription.removeDetail(detail);
        assertEquals(0, prescription.getDetails().size());
        assertNull(detail.getPrescription());
    }
}

