package org.example;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Song {

    @Id
    @Column(name = "song_id")
    private int songId;
    @Column(name = "song_name")
    private String songName;
    @Column(name = "singer")
    private String singer;
}
