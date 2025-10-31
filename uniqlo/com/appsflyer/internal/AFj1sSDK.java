package com.appsflyer.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import zr.g0;
import zr.q;

/* loaded from: classes.dex */
public final class AFj1sSDK {
    private static final List<Object> AFInAppEventParameterName(JSONArray jSONArray) {
        IntRange c10 = kotlin.ranges.f.c(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(q.i(c10));
        Iterator<Integer> it = c10.iterator();
        while (((ss.b) it).f31349c) {
            Object obj = jSONArray.get(((g0) it).nextInt());
            Intrinsics.checkNotNullExpressionValue(obj, "");
            arrayList.add(AFInAppEventParameterName(obj));
        }
        return arrayList;
    }

    @NotNull
    public static final Map<String, Object> valueOf(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "");
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "");
        Intrinsics.checkNotNullParameter(keys, "<this>");
        Sequence kVar = new us.k(keys);
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        if (!(kVar instanceof us.a)) {
            kVar = new us.a(kVar);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kVar) {
            Object obj2 = jSONObject.get((String) obj);
            Intrinsics.checkNotNullExpressionValue(obj2, "");
            linkedHashMap.put(obj, AFInAppEventParameterName(obj2));
        }
        return linkedHashMap;
    }

    private static final Object AFInAppEventParameterName(Object obj) {
        if (obj instanceof JSONArray) {
            return AFInAppEventParameterName((JSONArray) obj);
        }
        if (obj instanceof JSONObject) {
            return valueOf((JSONObject) obj);
        }
        if (Intrinsics.a(obj, JSONObject.NULL)) {
            return null;
        }
        return obj;
    }
}
