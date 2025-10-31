package com.appsflyer.internal;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import zr.q;

/* loaded from: classes.dex */
public final class AFe1zSDK {
    @NotNull
    public static final JSONArray AFInAppEventParameterName(@NotNull List<AFd1jSDK> list) {
        Intrinsics.checkNotNullParameter(list, "");
        List<AFd1jSDK> list2 = list;
        ArrayList arrayList = new ArrayList(q.i(list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((AFd1jSDK) it.next()).values());
        }
        return new JSONArray((Collection) arrayList);
    }

    public static final boolean AFInAppEventType(@NotNull HttpURLConnection httpURLConnection) {
        Intrinsics.checkNotNullParameter(httpURLConnection, "");
        if (httpURLConnection.getResponseCode() / 100 == 2) {
            return true;
        }
        return false;
    }
}
