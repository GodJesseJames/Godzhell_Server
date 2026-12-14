public class AttackNpc implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        if(c.attacknpc > 0) {
            c.sendMessage("You are already attacking an npc!");
        }

        else {
            c.attacknpc = c.inStream.readUnsignedWordA();
            if(c.debugMessages)
                c.sendMessage("Attacking npc: "+server.npcHandler.npcs[c.attacknpc].npcType);
            boolean Cant = false;
            if(server.npcHandler.npcs[c.attacknpc].attacknpc > 0) {
                Cant = true;
                c.sendMessage("You can't attack a dueling npc!");
            }
            boolean slayer = true;
            if(server.npcHandler.npcs[c.attacknpc].npcType == 41)
            {
                if(c.playerLevel[18] >= 1){slayer = true;} else{slayer = false; c.sendMessage("You need a slayer level of 1 to attack chickens.");}
            }
            if(server.npcHandler.npcs[c.attacknpc].npcType == 1632)
            {
                if(c.playerLevel[18] >= 60){slayer = true;} else{slayer = false; c.sendMessage("You need a slayer level of 60 to attack turoths.");}
            }
            if(server.npcHandler.npcs[c.attacknpc].npcType == 1621)
            {
                if(c.playerLevel[18] >= 20){slayer = true;} else{slayer = false; c.sendMessage("You need a slayer level of 60 to attack cockatrice.");}
            }
            if(server.npcHandler.npcs[c.attacknpc].npcType == 90)
            {
                if(c.playerLevel[18] >= 15){slayer = true;} else{slayer = false; c.sendMessage("You need a slayer level of 15 to attack skeletons.");}
            }
            if(server.npcHandler.npcs[c.attacknpc].npcType == 1648)
            {
                if(c.playerLevel[18] >= 30){slayer = true;} else{slayer = false; c.sendMessage("You need a slayer level of 30 to attack crawling hands.");}
            }
            if(server.npcHandler.npcs[c.attacknpc].npcType == 1832)
            {
                if(c.playerLevel[18] >= 40){slayer = true;} else{slayer = false; c.sendMessage("You need a slayer level of 40 to attack cave bugs.");}
            }
            if(server.npcHandler.npcs[c.attacknpc].npcType == 1637)
            {
                if(c.playerLevel[18] >= 50){slayer = true;} else{slayer = false; c.sendMessage("You need a slayer level of 50 to attack jellys.");}
            }
            if(server.npcHandler.npcs[c.attacknpc].npcType == 1607)
            {
                if(c.playerLevel[18] >= 65){slayer = true;} else{slayer = false; c.sendMessage("You need a slayer level of 65 to attack aberrant specters.");}
            }
            if(server.npcHandler.npcs[c.attacknpc].npcType == 1615)
            {
                if(c.playerLevel[18] >= 75){slayer = true;} else{slayer = false; c.sendMessage("You need a slayer level of 75 to attack abbysal demons.");}
            }
            if(server.npcHandler.npcs[c.attacknpc].npcType == 2783)
            {
                if(c.playerLevel[18] >= 90){slayer = true;} else{slayer = false; c.sendMessage("You need a slayer level of 90 to attack dark beasts.");}
            }
            if (c.attacknpc >= 0 && c.attacknpc < server.npcHandler.maxNPCs && slayer == true && server.npcHandler.npcs[c.attacknpc] != null && !Cant) {

                if(server.npcHandler.npcs[c.attacknpc].followPlayer < 1 || server.npcHandler.npcs[c.attacknpc].followPlayer == c.playerId || c.inwildy2 == true) {
                    c.IsAttackingNPC = true;
                    server.npcHandler.npcs[c.attacknpc].StartKilling = c.playerId;
                    server.npcHandler.npcs[c.attacknpc].RandomWalk = false;
                    server.npcHandler.npcs[c.attacknpc].IsUnderAttack = true;
                    if(server.npcHandler.npcs[c.attacknpc].absX != c.absX && server.npcHandler.npcs[c.attacknpc].absY != c.absY)
                        c.faceNPC(c.attacknpc);
                }
                else {
                    c.sendMessage("");
                } } else {
                c.ResetAttackNPC();
                c.ResetAttackNPC2();
            }
        }
    }
}
