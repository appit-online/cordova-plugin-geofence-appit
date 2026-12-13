package com.appit.cordova.geofence;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;

public class GeoNotificationStore {
    private LocalStorage storage;

    public GeoNotificationStore(Context context) {
        storage = new LocalStorage(context);
    }

    public void setGeoNotification(GeoNotification geoNotification) {
        storage.setItem(geoNotification.id, Gson.get().toJson(geoNotification));
    }

    public GeoNotification getGeoNotification(String id) {
        String objectJson = storage.getItem(id);
        return GeoNotification.fromJson(objectJson);
    }

    public List<GeoNotification> getAll() {
        List<String> objectJsonList = storage.getAllItems();
        List<GeoNotification> result = new ArrayList<GeoNotification>();
        for (String json : objectJsonList) {
            GeoNotification geo = GeoNotification.fromJson(json);
            if (geo != null) {
                result.add(geo);
            }
        }
        return result;
    }

    public void remove(String id) {
        storage.removeItem(id);
    }

    public void clear() {
        storage.clear();
    }
}
