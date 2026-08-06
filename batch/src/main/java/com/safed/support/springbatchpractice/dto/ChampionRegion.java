package com.safed.support.springbatchpractice.dto;

public enum ChampionRegion {

    DEMACIA("데마시아"),
    NOXUS("녹서스"),
    IONIA("아이오니아"),
    PILTOVER("필트오버"),
    ZAUN("자운"),
    FRELJORD("프렐요드"),
    SHURIMA("슈리마"),
    TARGON("타곤"),
    IXTAL("익스탈"),
    BILGEWATER("빌지워터"),
    SHADOW_ISLES("그림자 군도"),
    BANDLE_CITY("밴들 시티"),
    VOID("공허"),
    RUNETERRA("룬테라");

    private final String displayName;

    ChampionRegion(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

}
