package ze;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* compiled from: KeysMap.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f38326a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final int f38327b = 64;

    /* renamed from: c, reason: collision with root package name */
    public final int f38328c;

    public d(int i10) {
        this.f38328c = i10;
    }

    public static String a(int i10, String str) {
        if (str != null) {
            String trim = str.trim();
            if (trim.length() > i10) {
                return trim.substring(0, i10);
            }
            return trim;
        }
        return str;
    }

    public final synchronized boolean b(String str, String str2) {
        boolean equals;
        if (str != null) {
            String a10 = a(this.f38328c, str);
            if (this.f38326a.size() >= this.f38327b && !this.f38326a.containsKey(a10)) {
                Log.w("FirebaseCrashlytics", "Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f38327b, null);
                return false;
            }
            String a11 = a(this.f38328c, str2);
            String str3 = (String) this.f38326a.get(a10);
            if (str3 == null) {
                if (a11 == null) {
                    equals = true;
                } else {
                    equals = false;
                }
            } else {
                equals = str3.equals(a11);
            }
            if (equals) {
                return false;
            }
            HashMap hashMap = this.f38326a;
            if (str2 == null) {
                a11 = "";
            }
            hashMap.put(a10, a11);
            return true;
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public final synchronized void c(Map<String, String> map) {
        String a10;
        int i10 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                String a11 = a(this.f38328c, key);
                if (this.f38326a.size() >= this.f38327b && !this.f38326a.containsKey(a11)) {
                    i10++;
                }
                String value = entry.getValue();
                HashMap hashMap = this.f38326a;
                if (value == null) {
                    a10 = "";
                } else {
                    a10 = a(this.f38328c, value);
                }
                hashMap.put(a11, a10);
            } else {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
        }
        if (i10 > 0) {
            Log.w("FirebaseCrashlytics", "Ignored " + i10 + " entries when adding custom keys. Maximum allowable: " + this.f38327b, null);
        }
    }
}
