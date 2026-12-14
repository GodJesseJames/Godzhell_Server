public class MapRegionFinish implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        // we could use this to make the char appear for other players only until
        // this guys loading is done. Also wait with regular player updates
        // until we receive this command.
        //public boolean process() {// is being called regularily every 500ms
        //writePlayers();
        c.hasntLoggedin = true;

        //NewObjects();
        if(c.nonWild() && !Boundary.isIn(c, PestControl.LOBBY_BOUNDARY) && !Boundary.isIn(c, PestControl.GAME_BOUNDARY))
        {
            c.removeWalkableInterface();
        } else if (Boundary.isIn(c, PestControl.LOBBY_BOUNDARY)) {
            c.walkableInterface(18786);
            PestControl.drawInterface(c, "lobby");
        } else if (Boundary.isIn(c, PestControl.GAME_BOUNDARY)) {
            c.walkableInterface(18804);
            PestControl.drawInterface(c, "game");
        }

        server.getGlobalObjects().updateRegionObjects(c);
        c.Deleteobjects();
        c.Deletewalls();
        c.OBJECTS();
        c.getFarming().regionChanged();
        ItemHandler.loadRegion(c, c.getRegionId());
        c.getBlastFurnace().blastvatbits();


        c.println_debug("Loading finished.");
    }
}
