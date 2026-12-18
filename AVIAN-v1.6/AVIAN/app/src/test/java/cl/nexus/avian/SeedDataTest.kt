package cl.nexus.avian

import cl.nexus.avian.data.local.SeedData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SeedDataTest {
    private val valid = setOf("LC", "NT", "VU", "EN", "CR", "DD")

    @Test fun idsAreUnique() {
        assertEquals(SeedData.species.size, SeedData.species.map { it.id }.toSet().size)
    }

    @Test fun noEmptyFields() {
        SeedData.species.forEach {
            listOf(it.commonName, it.scientificName, it.family, it.order, it.description, it.diet,
                it.habitat, it.distribution, it.behavior, it.reproduction, it.source, it.dataStatus)
                .forEach { f -> assertTrue("Campo vacío en ${it.commonName}", f.isNotBlank()) }
        }
    }

    @Test fun conservationCodesAreValid() {
        SeedData.species.forEach { assertTrue(it.conservation in valid) }
    }

    @Test fun scientificNamesHaveGenusAndSpecies() {
        SeedData.species.forEach { assertTrue(it.scientificName.trim().split(" ").size >= 2) }
    }

    @Test fun commonNamesAreUnique() {
        assertEquals(SeedData.species.size, SeedData.species.map { it.commonName }.toSet().size)
    }

    @Test fun scientificNamesAreUnique() {
        assertEquals(SeedData.species.size, SeedData.species.map { it.scientificName }.toSet().size)
    }

    @Test fun zonesOnlyReferenceExistingSpecies() {
        val ids = SeedData.species.map { it.id }.toSet()
        cl.nexus.avian.core.common.ZONES.forEach { (zone, set) ->
            assertTrue("Zona $zone tiene ids inexistentes", ids.containsAll(set))
        }
    }
}
