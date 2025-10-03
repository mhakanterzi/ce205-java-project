

### Project Description

## CE205 Final Homework Mehmet Hakan Terzi & Burak Efe Şişman & Duygu Ayvaz 2024-2025

![logo](assets/valar.JPG)

#### This repository is created for the final project of the CE204 Object-Oriented Programming Class, developed by Mehmet Hakan Terzi and Burak Efe Şişman.

---

### Releases

[All releases](https://github.com/mhakanterzi/ce204-final-project-mehmeth-hakan-terzi-burak-efe-sisman-java/releases) and [Latest Release](https://github.com/mhakanterzi/ce204-final-project-mehmeth-hakan-terzi-burak-efe-sisman-java/releases/latest)

### Test Coverage

**Coverage**

- ![Test Coverage](assets/badge_combined.svg)

**Branch Coverage**

- ![Branch Coverage](assets/badge_branchcoverage.svg)

**Line Coverage**

- ![Line Coverage](assets/badge_linecoverage.svg)

**Method Coverage**

- ![Method Coverage](assets/badge_methodcoverage.svg)

---

### Installation

##### You can download the jar file from the [releases page](https://github.com/mhakanterzi/ce204-final-project-mehmeth-hakan-terzi-burak-efe-sisman-java/releases/latest/download/music-manager.jar) and run the application using the following command:

```bash
java -jar music-manager.jar
```

---

### Usage

##### After downloading the jar file and executing the command above, the **Music Manager** application will launch, allowing you to manage songs, artists, genres, playlists, and more through an intuitive GUI.

---

### Contributing

#### Mehmet Hakan Terzi

#### Burak Efe Şişman

#### Duygu Ayvaz


---

### License

This project uses AGPL-3.0 license.

---

### Dependencies

The project has no external dependencies. The application runs with only **Java**.

---

### Features

#### Music Manager Application

#### UML Code

```java
class UserAuthenticationDatabase {

  DataSource dataSource;

  // Methods
  void createTable() {}
  boolean registerUser(String username, String password) {}
  boolean authenticateUser(String username, String password) {}
  String register(String username, String password) {}
  String logIn(String username, String password) {}
  Connection getConnection() {}
}

interface DataSource {
  Connection getConnection();
}

class PlaylistManagerGUI {
  JFrame frame;
  JTable table;
  DefaultTableModel tableModel;

  // Methods
  static void launchApp() {}
  JFrame fetchFrame() {}  
  void initialize() {}
  void loadPlaylistData() {}
  void addPlaylist() {}
  void updatePlaylist() {}
  void deletePlaylist() {}
}

class SongManager {
  // Methods
  void addSong(Song song) {}
  void removeSong(String songId) {}
  List<Song> getAllSongs() {}
  // Additional song management methods
}

class ArtistManager {
  // Methods
  void addArtist(String artistName) {}
  void removeArtist(String artistName) {}
  List<Artist> getAllArtists() {}
  // Additional artist management methods
}

class GenreManager {
  // Methods
  void addGenre(String genreName) {}
  void removeGenre(String genreName) {}
  List<Genre> getAllGenres() {}
  // Additional genre management methods
}

class PlaylistMenu {
  // Methods
  void createPlaylist(String name) {}
  void addSongToPlaylist(String playlistId, String songId) {}
  void removeSongFromPlaylist(String playlistId, String songId) {}
  // Additional playlist management methods
}

class SearchMenu {
  // Methods
  List<Song> searchSongs(String query) {}
  List<Artist> searchArtists(String query) {}
  // Additional search functionality
}

class PopularSongsMenu {
  // Methods
  List<Song> getPopularSongs() {}
  // Additional popular songs functionality
}

class RelationshipsManagerGUI {
  // Methods
  void manageArtistRelationships() {}
  // Additional relationship management
}

class GraphTraversalGUI {
  // Methods
  void performBFS(String artistId) {}
  void performDFS(String artistId) {}
  // Additional traversal methods
}

class ConnectedComponentsMenu {
  // Methods
  void findConnectedComponents() {}
  // Additional connected components methods
}

class HuffmanCodingGUI {
  // Methods
  void performHuffmanCoding() {}
  // Additional Huffman coding methods
}
```

#### Application Features

- **Manage Songs**: Add, remove, update, and view songs.
- **Manage Artists**: Add, remove, update, and view artists.
- **Manage Genres**: Add, remove, update, and view genres.
- **Manage Playlists**: Create playlists, add or remove songs from playlists.
- **Search Songs**: Search for songs and artists based on user queries.
- **Popular Songs**: View and manage popular songs.
- **Manage Relationships**: Handle relationships between different entities.
- **Artist Relationships (BFS/DFS)**: Explore artist relationships using graph traversal algorithms.
- **Connected Components**: Analyze connected components within artist relationships.
- **Huffman Coding**: Implement Huffman coding for data compression.

---

### Testing

#### Each method's correctness is verified by corresponding JUnit 4 test methods.

---

### Support

### Uğur Coruh:

![ugurcoruh](https://avatars.githubusercontent.com/u/7415667?v=4)

---

### Contact

[Hakan's Github](https://github.com/mhakanterzi)

[Burak's Github](https://github.com/burakefesismann)

[Duygu's Github](https://github.com/duyguayvaz)

---

### Acknowledgments

We would like to express our gratitude to Asst. Prof. Dr. Ugur CORUH for his guidance and support throughout the development process. Thank you for everything that contributed to our success.

---



### Diagrams


#### Container Diagram

![container](//www.plantuml.com/plantuml/png/bLR1RkCs4BthAwQ-r0kiuqjFUoZMjRV95dRNZMq4FGMqD9Q9KgGmf18OnVvxXwB4Hf4siNomf4VEc_V8qOYVhHFaga8bFqcTgYh3YXISdIljf_cSnFDDBjsvEbOMAJNQeNOtgIdcfHBQXysiovGypfU_pBOUEcpMyq9OXyJGuv8ZXDH8DwLFaVmCQt4nbGEcEicy8k6aqSbwyVUtm_vn_UNt_UFzrzkx_VH3ugHJ29lAoXGsGeiS2yuDkmjp5p23I0qhAN8IXMTVfCwGJRP8rkZf8Yka_WYJ-Ygj8y6Z4mO2dmKRo3fYB0YTWRSB9L8XhVNWpUH3othW8URmbqcuMd1dXAAMMaIfBRip3GWvQaBx4PWbvqkfn4MnBBxrAGKv_-0piPF6vs-cqfcWInAU7zldwMQpyqQ6bsVo0VvDW7znaQOFU5oK9OVm3V2TacbjrrluGpo9MiAk9Abp3st9FCaCBGXuvW2f7T99f0WdGy4EJxpIK5JJKRGwJbV2YQEmoFdkX3t3NXmLMfz-vmpvv4g5PPqHAk4mWun3c33IzNcdjQYm97Hx-Cfijnw11WB6ekdTS_0RAwBErlYAmkFl5JNCPhz2Qm8-mUGUHMRd3oGTsZ2v5Zo99D_V4kvNiQDxny1ridteW5uFNoStK8nH6tQtetTHGzSf3k5zpSt0LQeZpHZTJP5sbMyzUBNsbgAlFWvTfJzIZNEWJ2xr1dN5ajR-7ln3N-wTq9b26tgPgDmPjMlU-hxmIFgstYxDgEf6GUcvaRsh7_gwkxqdXC2fqgdF9fHqbxxoIDoN_bU59EDRFK8iOMgA0dLMsxIDwlik-WFvAsdzhZPlr2kcllo1LCDRy6hc63iSLnBMNxAcC5ddydyG6hGryx9wNiG2Gv3XIyISWaqjYg66sK_yPdd5-PYDiPUJACzx4az8LgYcvtiC8ZZyGc-HJeOA2pK3k3ZRbDYU1dX2ssK8LG3FiXmmsvFHyxf8Ks_E3X6Ewc6ch9GW_treQtCR8F3OkvNPnF_ei_6AVhWUkopZgb5hJ1rclWADHkrQ4yjs1E9Grqk_5qSoleiXKhShhD4z6_fdm6HVnLjU1zECsZ7hwbuTjul5rS3xUsNTJDKpJHaFgE_tbPZn-euI3xvzO_x_kp-NBZcWqat_Jmv-DbE7qoKJCs2J-hpTWLTOAdC9oWkZfJDaFTiQSywUxEw-FV3f__RBdoi--Nzcg2fKyXy0)


#### Component Diagram

![component](//www.plantuml.com/plantuml/png/ZLLDRzim3BthLsYzxBBs5mn5ipH8XoP3qAQx33bmDcCBaoL3aWTa7_zzLOoQ44C3EuRlMNny_CXTJ13Iq5drhiQZSQYVLilzuijwizALXHYLUg_lHsJfkzuxT2cg7geVqA2-MhzyrXiuORZIlvNMtzRe0cx1lOBX5JlasABkZDkY6mvdHe2-tGVuYI62VUFiV3zO2C_UDN6Yvb_ihIUqa8ntiJLzPDZ3S3nsu9Q-DgwPaeTaOcBCZM-CepG8eMgddpiB9sjYcW9BxnnM2MioWCW-9dfD_LLapQSX6eSnwenNiovTgkIraoh6oNe2ncYyep1t-DAQS-HnkrlOnWUJsgxKVGy92hKF4DizVBVuyV73rzl3MsWBFGMotCDK6jMK2l5befTah4cd8jSp1WFM_ChfCfkch-YykXWqVNrzousboVi_c7M1uQmd31Kwn1f1Adc3sFJB-TWsY9IvxP3BAuQ2QD9KbT_EFqch8EEqQg9-3WkUCWeVPFfYzX6Hn8J8AozNDS-MkyrkXf1UPF0gycgm4vEyfkKjLsHyv6ALMIaoYSJDKqWTqVYPu4w8PlBneyVO3IiRdod59S_sa1bwvP991gFaoXWIp21veWavCbVw53qBAIwT6Z_KDpT_Rld16wK86CcJGSedmkeENPt_vVy1)


#### Class Diagram

![class](//www.plantuml.com/plantuml/png/jLfRRziw4du--HL2pukoZWEqZqPX7EUIDerpWUrciIYAW95eMwUovDKbNP-k__iEHOr8JKIJNkUy9FBCnuyKEHn-9FL7Nh2iA5VnKH2pFFS-yIJZjonX2vvz-dhjVVls9tjXWo1TdRwmc6MhD5iiopZAJrTb7WMd1F_zk_VhwBSUiVeBxVUWLSVnqM_zE6LXPSlzuu7taaOX65aeRPg9Xr51RI6FUS7Rrct7ktY_m4nVhjyVUk_Ulsi31vxUMftApF5b7EN5nyerhEcGftAviLpmEIlZGXIuJU75NX76wAdvlbnbR2K9wyUF_-ttwHZMu6cQBAp3AK1o3Fk_83AAADXwESyY5Z_oB8_IvElr1RG3K838uTyTr3hmfaKMLIQ89MWZCLRzG87nSxaYjdNCDkTfcHG3BqeA22FH6f_MSkBHIeIDrY5Wj8hZ0oYn_88NqxgqVumEQHyX1_N8eEqiWasaZWVi2d3KdP5hDTCNmCWNABqTvBKeKhMBl2l1gMPgVKfnKH9aVCKJlUqwYJAtnrc1YbHojZg3_xjaSUwd0-_--KyU2FXpciQS9U1SidnvdeOSUsbx17zvDcS1zwPLs4P_iUTOJX7T01FbzBIQ4bsvOf-aHsVBfykxoUNJrVNuaiw0cQXuu7s6DbUF7-j0axCSK8MmJgE_E0wvNezFC-KkffozS9fHUvXHEmTRzIaCOYfAsv7bEcIOUzCuRC-UXFyq5eG0D_DN7ipXXfGfy-K_z5GBGHhZAzTbH-4gIcvvKbe7j47MwrVpUyVAXKcZSSfvrtZ574LV5McDHyH_h9TyQ1kEvV8d-UYIwBJGDUrtN-Am-RjO26RGxW5jdTdDeYC6gf-GWNQ7WOMY1hHVTo-I3I7sOSRMora64oVBMUmaVMY9EXLKYahsr5N4ut3WVPdn_yXdS8DtmNVuCvwNCVWvgntYKIG3MfrlYZ-CeNcKX0-iM9vTJRKeGkk5PjqQO-1LhNl5GhkqXP208KXrWqtpK5gCfNHTnYmJ8PSxfG9I03C2DVkcwOrfMY-WzRw8qIcFUL3mKFZK41YcZyxZF8kGoCY0abKOXv9BJ20DATnkJ5Is4b97qKgvQ_JdSZvViGGM-SX1lkferB5PceBGk8CMm8zb0-3vmBjbwu_dIvQne82yB5UWeIZ2HHXnXS85jW43gWUjM6Syp_sG5KnVvpO5__OT025l8FZ0mmi08qRJEVtdCeh3gmpa3a-23TH9Q4bZhvE2Bw0TMB9-yrd6kJy75a2RYc34QIMnItpYgumJ7fHP7hrmFu6ViYjFl40yKn7O_vb51J-B2caVvMUR0bYVqQ3aGPX2pug-k2-BTIdSdAqK3_mA9tp5eaJI884VHdMvwqGLGzepqMQO05koa5ZZ1e7EMv-ajNFfONa_URrTU2NlyzgMcEIsp1cv-3lmr3HzKw5CfpQ-0IehdBrLArp12spxyNuw7Fd8iBdbQmN6NAsRV9lOEl5icHmBwBCZo3WhE7h86GMQoJ551twxG_6WpLtqaEHl8NFNOPIXjOAWVQWQfxMgmhZHqMN4mkoof6Xrw4hPRN_db0iCnnizq_R6V1vWtv2RP_---zwgchf7RcuVHl4YXRozN5axHWVN_GDOICHy_30TPHdR-6jMG4iIhTdGj6evXC9Jph9WwHUWQjLIG4lKEG-NAwgCN4ycs_0wDRID1X5dtzlPppEfxcDXPIAPGff8bY16b0vu-DF2KwTLJf9ET4q5-Fvc8lTT0VQNbSk-PnK5ZGnKuU9oLjdj16ybRDlCDVOyJP9g3t0E0vWcF2dSTYU6SYAwpLj7iC_1jJmhYo9Dm2KVO3eOwAmxIn7X7MKTzfE66W_PLLfe3zzR6iYR7MPUZDE5uqcJZaQzqhBvXvqRvSlqvqIaXHLFGiSj9jP_-2aDChtfIKsBj1LOrju6cBEgDznUz2H7rr7wpcD_zuDu5a9WnJ5xJZDMG8jgC4ux1EB9h1txjbi4O4RH9XzHzQDdu0LwatBtSj1xhRVPU-CWcKYoSLO8f01g16fsoeRII5PyQIHhFXh9gezcQmP5ovvBhs5GkXTDwHiYPqDMULsfwF99MTsNKCfVezspReEagU3hz792BckKStHnUttt921teziTY8VHTFhF-yc5DjCQn8f5Of8kSdH--wucgKhwCemMWDNFG1RmrZnhnTGgIiO49ovxlkQ0AtCHdk9HdzZzOCc37mq0JnrGU-VvppGBEwvfP5oBSbLKL-g-2WumeIet3nb9s2GuzvgPTCn6azdrT4P7JGQewOvD4dPUihNg4WFnEvdFPhBVHTSZifNGoQAnywhD0OkNROXrlsqphoy2_xxh1lp3ZhOUIeHBfl6DCQLlBLc6BYPu1TYCHbrUxZYTaeI2uaLEPJ3VqOohbLTcJ7LutEIqWKSpe4BriBA31TyyYWkUJKI3j214-zbcjbbplu0_sCSsDOWjEqWAKXft7KYF90nSEWQ8VgpMk_EHekXuxJsE4cWocjxVVQAfI7IGAH49giuqfDNXqqC4Cur8G8ZIqa_pbOi8gCw9t20i2QV2fN75s4uvqW-Epbh4oDhheCSN54slKoZSUgtI4nrqtg1eLubEfbuwFz0F2SzmPe51sGK5SQoCziCBUg8karhTiBhSXCTIBI-ZTRw7t2NbYEerUFSIlpjI7ue_NSkGPKcvkjOQkp0cRt2OFgPq-ylazszF-S52UOW2V_ytSd_OdPiDzNIUzkpvLKOTt6sZBQPxp_FSrxxYQESz_ViDaghq4HG9wsree3MgwSXdh_p_AZMF4jF1dfGvl44FdRyQSP-1zCBV9QtH0lKA7OdxuIxjbeeBvuv3KipJz9HKRD2DlXwjVUTt8KWZQgN7-DHX5cYqIZUPPfv-bCyWwbmlOWr2wM4y-jUuOz-c9E1QwXpjSmka5959wFtEsrb3ULHA-9ke9JJZNR5jm-Q8Hms5UBfjKneA0KhWQopRdTUdH3QWlP4EQ53ouPqIapSdZv2lMUurfgURfySd-vH3kFkduahfzeFcqr_KmNLo6KV93nvMZvT9aMsgzWs7UWNZ-z75qzNeV7O_UPfzdbnEFz-FePOmBO56J4TicHybKG5jQIIsY9SbUFqVV3FmRfhFgY4NrAOJ3rws1FIZYWxeH5NWiOa0jEcd9HaNBwb55c1KuhmHCLpnAzlZSC-BMp9EPe5glqQYHUg5Kaz4jk-Q46ONuOYuYcBkp-6F-FxGp8nGA_Fsw0-UXEKg_Xy0)


#### Use Case Diagram

![useCase](//www.plantuml.com/plantuml/png/TPBFZfim48VlynIZN7hQ5Su6I7geTXMfkRHgb3Izkp05gyP6_jCeglhk3In87edS_Ctl6vl1VlL1kX0x3Pf-1GmMdMhQWBLoL0Lb3O2iWdLuyUIcvLlTAJEj3v5y0EXbzLisXAlppGVgy7CqOxTVuLz0Z9ugwU_n5zieiqBfyR8NQN2YHlb0RihMQVPLcc7l0nb7VX9U5eIpDSsSRnRoDnUK3xEHBnX7BMywSOhKEPDqLJib9KjQUyKJLRRhoDHo6dpqjWkdxAtMygTrJDobuWz5LppQFchfs5WYIxM3atsBtvtyGyvBZTzwufiA0Vy0Xgl3fwTFGo65TGgR5F8KYXJA5BOfY0nWV1apCrepUc6qOPGpAXYLZBQCTen4nb40Z4zrFf9HcT8uo0SyaNx_bQtgFTm_6PzZ_ppsuaTKfjAn9XXehkUiNZpmTmzyaJre46An0rx9rB7Jy1y0)


#### Sequence Diagram

![sequence](//www.plantuml.com/plantuml/png/dPN1ZjCm48RlVWeVKsbNU-U0Tg6ee6K1YLskrIGPiWR7Zko9bl8oVOQ-G_Qz66T3qeuiLD53r9dCvz_-_QkzZWI1-jOggCW7VTjR2suuLCD1gTBtheQmqnzzOzmTkdvftTIjR6tG1Rm31ms6pSE7vSLNxvgZlggye-3j2J0tqx3itGGoaMJtYuMTpVJV-hOB6AFnxkyhXOuCJLkSYb5f-ZufJDMyigg1e8I8-Zt4ntieBMvljz-sIXtvf2zVBmRfLxe5uugLlj8sDOi-Od3GueNk8COd7-gLMiQPFJaSyzKZLZyVcCgY9zECYvqnto3Dv4g9rvSPmQIbFvS_i2BUjUEJIHLnmj9xY-1q4VkgmXYlleEnVS2JWp5pP19JQnCxzlN55YrGfS2IVZViMMvZWddUwpVml8Sm7Enms4LGcZ_2zJc3lBhlqCrriHh7vvg7PJePCSwG0Mj-OsPUX5QEo-ta5Q2knsRHfEUdyKAOavCIFfFCtdxNqy9SZFCJcac24ANG8r-8ZPZL6ciUS_YapzXSrX4PdQmV_mYFY8rkkM0gUn_o1fEfgLT4VgoHU8aNVJ4fM05A8baZVd8cgfgQQJQPDEABMv8vOwLx_4LdhBBiN_1Ohu4WTu1CZXQbYt4wdoAf9KCaT58vHMXqjCvVWpn4FZq2--_meAkLkkPd-X_y0m00)


---

### Additional Information

#### Project Structure

The project follows a modular structure separating concerns such as data management, user interface, and business logic. This ensures maintainability and scalability.

#### Future Enhancements

- **User Authentication**: Implement user registration and login functionalities to personalize the music management experience.
- **Advanced Search**: Enhance search capabilities with filters and advanced querying options.
- **Data Persistence**: Integrate a database system to persist data across sessions.
- **UI Improvements**: Refine the user interface for better user experience and accessibility.

---