package org.example.concertticket.model.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "sectors")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SectorEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "sector_name")
    private String sectorName;

    @Column(name = "capacity", nullable = false)
    private int capacity;

    @Column(name = "rows_count")
    private int rowsCount;

    @Column(name= "seat_per_row")
    private int seatPerRow;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name ="is_seated")
    private boolean isSeated;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "zone_id")
    private VenueZoneEntity zone;

    @OneToMany(mappedBy = "sectorEntity",
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SeatEntity> seats;
}
