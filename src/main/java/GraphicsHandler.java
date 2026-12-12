import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class GraphicsHandler {

	private static final List<GraphicSpell> ACTIVE_SPELLS = new ArrayList<GraphicSpell>(150);

	GraphicsHandler() {
		// Utility class
	}

	public static void createSpec(int castId, int casterY, int casterX,
								  int offsetY, int offsetX,
								  int angle, int speed,
								  int startHeight, int endHeight,
								  int enemyY, int enemyX,
								  int mageAttackIndex) {

		for (Player player : server.playerHandler.players) {

			if (player == null) {
				continue;
			}

			if (!(player instanceof client)) {
				continue;
			}

			client person = (client) player;

			if (person.playerName == null || person.disconnected) {
				continue;
			}

			// Optional distance check
			// if (person.distanceToPoint(enemyX, enemyY) > 60) {
			//     continue;
			// }

			person.specspell(
					castId,
					casterY,
					casterX,
					offsetY,
					offsetX,
					angle,
					speed,
					startHeight,
					endHeight,
					enemyY,
					enemyX,
					mageAttackIndex
			);
		}
	}

	public static void addSpell(int castId, int casterY, int casterX,
								int offsetY, int offsetX,
								int angle, int speed,
								int moveGfxId,
								int startHeight, int endHeight,
								int finishId,
								int enemyY, int enemyX,
								int mageAttackIndex) {

		GraphicSpell spell = new GraphicSpell(
				castId,
				moveGfxId,
				finishId,
				casterX,
				casterY,
				offsetX,
				offsetY,
				angle,
				speed,
				startHeight,
				endHeight,
				enemyX,
				enemyY,
				mageAttackIndex
		);

		ACTIVE_SPELLS.add(spell);

		createSpell(spell);
	}

	public static void createSpell(GraphicSpell spell) {

		for (Player player : server.playerHandler.players) {

			if (player == null) {
				continue;
			}

			if (!(player instanceof client)) {
				continue;
			}

			client person = (client) player;

			if (person.playerName == null || person.disconnected) {
				continue;
			}

			// Optional distance check
			// if (person.distanceToPoint(spell.getTargetX(), spell.getTargetY()) > 60) {
			//     continue;
			// }

			person.firespell(
					spell.getCastId(),
					spell.getCasterY(),
					spell.getCasterX(),
					spell.getOffsetY(),
					spell.getOffsetX(),
					spell.getAngle(),
					spell.getSpeed(),
					spell.getMoveGfxId(),
					spell.getStartHeight(),
					spell.getEndHeight(),
					spell.getFinishId(),
					spell.getTargetY(),
					spell.getTargetX(),
					spell.getLockOn()
			);
		}
	}

	public static void removeGFX(int castId, int enemyX, int enemyY) {

		Iterator<GraphicSpell> iterator = ACTIVE_SPELLS.iterator();

		while (iterator.hasNext()) {

			GraphicSpell spell = iterator.next();

			if (spell.getCastId() == castId
					&& spell.getTargetX() == enemyX
					&& spell.getTargetY() == enemyY) {

				iterator.remove();
			}
		}
	}

	public static List<GraphicSpell> getActiveSpells() {
		return new ArrayList<GraphicSpell>(ACTIVE_SPELLS);
	}

	public static class GraphicSpell {

		private final int castId;
		private final int moveGfxId;
		private final int finishId;

		private final int casterX;
		private final int casterY;

		private final int offsetX;
		private final int offsetY;

		private final int angle;
		private final int speed;

		private final int startHeight;
		private final int endHeight;

		private final int targetX;
		private final int targetY;

		private final int lockOn;

		public GraphicSpell(int castId,
							int moveGfxId,
							int finishId,
							int casterX,
							int casterY,
							int offsetX,
							int offsetY,
							int angle,
							int speed,
							int startHeight,
							int endHeight,
							int targetX,
							int targetY,
							int lockOn) {

			this.castId = castId;
			this.moveGfxId = moveGfxId;
			this.finishId = finishId;
			this.casterX = casterX;
			this.casterY = casterY;
			this.offsetX = offsetX;
			this.offsetY = offsetY;
			this.angle = angle;
			this.speed = speed;
			this.startHeight = startHeight;
			this.endHeight = endHeight;
			this.targetX = targetX;
			this.targetY = targetY;
			this.lockOn = lockOn;
		}

		public int getCastId() {
			return castId;
		}

		public int getMoveGfxId() {
			return moveGfxId;
		}

		public int getFinishId() {
			return finishId;
		}

		public int getCasterX() {
			return casterX;
		}

		public int getCasterY() {
			return casterY;
		}

		public int getOffsetX() {
			return offsetX;
		}

		public int getOffsetY() {
			return offsetY;
		}

		public int getAngle() {
			return angle;
		}

		public int getSpeed() {
			return speed;
		}

		public int getStartHeight() {
			return startHeight;
		}

		public int getEndHeight() {
			return endHeight;
		}

		public int getTargetX() {
			return targetX;
		}

		public int getTargetY() {
			return targetY;
		}

		public int getLockOn() {
			return lockOn;
		}
	}
}