package ge;

import android.text.TextUtils;
import com.google.firebase.abt.AbtException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import je.a;

/* compiled from: AbtExperimentInfo.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f14755g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};
    public static final SimpleDateFormat h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* renamed from: a, reason: collision with root package name */
    public final String f14756a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14757b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14758c;

    /* renamed from: d, reason: collision with root package name */
    public final Date f14759d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14760e;

    /* renamed from: f, reason: collision with root package name */
    public final long f14761f;

    public a(String str, String str2, String str3, Date date, long j10, long j11) {
        this.f14756a = str;
        this.f14757b = str2;
        this.f14758c = str3;
        this.f14759d = date;
        this.f14760e = j10;
        this.f14761f = j11;
    }

    public static a a(Map<String, String> map) {
        String str;
        d(map);
        try {
            Date parse = h.parse(map.get("experimentStartTime"));
            long parseLong = Long.parseLong(map.get("triggerTimeoutMillis"));
            long parseLong2 = Long.parseLong(map.get("timeToLiveMillis"));
            String str2 = map.get("experimentId");
            String str3 = map.get("variantId");
            if (map.containsKey("triggerEvent")) {
                str = map.get("triggerEvent");
            } else {
                str = "";
            }
            return new a(str2, str3, str, parse, parseLong, parseLong2);
        } catch (NumberFormatException e10) {
            throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e10);
        } catch (ParseException e11) {
            throw new AbtException("Could not process experiment: parsing experiment start time failed.", e11);
        }
    }

    public static void d(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        String[] strArr = f14755g;
        for (int i10 = 0; i10 < 5; i10++) {
            String str = strArr[i10];
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    public final a.c b(String str) {
        a.c cVar = new a.c();
        cVar.f17997a = str;
        cVar.f18008m = this.f14759d.getTime();
        cVar.f17998b = this.f14756a;
        cVar.f17999c = this.f14757b;
        String str2 = this.f14758c;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        cVar.f18000d = str2;
        cVar.f18001e = this.f14760e;
        cVar.f18005j = this.f14761f;
        return cVar;
    }

    public final HashMap c() {
        HashMap hashMap = new HashMap();
        hashMap.put("experimentId", this.f14756a);
        hashMap.put("variantId", this.f14757b);
        hashMap.put("triggerEvent", this.f14758c);
        hashMap.put("experimentStartTime", h.format(this.f14759d));
        hashMap.put("triggerTimeoutMillis", Long.toString(this.f14760e));
        hashMap.put("timeToLiveMillis", Long.toString(this.f14761f));
        return hashMap;
    }
}
