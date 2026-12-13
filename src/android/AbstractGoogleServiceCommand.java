package com.appit.cordova.geofence;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class for geofence commands. GeofencingClient talks to Play services on its own,
 * so the deprecated GoogleApiClient connect/disconnect cycle is not needed (and its
 * failure path never reported back to the caller).
 */
public abstract class AbstractGoogleServiceCommand {
    protected Logger logger;
    protected List<IGoogleServiceCommandListener> listeners;
    protected Context context;

    public AbstractGoogleServiceCommand(Context context) {
        this.context = context;
        logger = Logger.getLogger(context);
        listeners = new ArrayList<IGoogleServiceCommandListener>();
    }

    public void addListener(IGoogleServiceCommandListener listener) {
        listeners.add(listener);
    }

    public void Execute() {
        try {
            ExecuteCustomCode();
        } catch (Exception exception) {
            // e.g. SecurityException when location permission is missing
            logger.log("Executing geofence command failed", exception);
            CommandExecuted(exception);
        }
    }

    protected void CommandExecuted() {
        CommandExecuted(null);
    }

    protected void CommandExecuted(Object error) {
        for (IGoogleServiceCommandListener listener : listeners) {
            listener.onCommandExecuted(error);
        }
    }

    protected abstract void ExecuteCustomCode();
}
