package Actions;

import Player.Worker;

/**
 * Enum to represent the types of functionalities
 * of each {@link Action}, mainly used to determine
 * the type of an {@link Action} without the need for casting
 */
public enum ActionFunctionality {
    MOVE,
    BUILD,
    NONE
}
