package r6;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: LazyHeaders.java */
/* loaded from: classes.dex */
public final class j implements h {

    /* renamed from: b, reason: collision with root package name */
    public final Map<String, List<i>> f29063b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Map<String, String> f29064c;

    /* compiled from: LazyHeaders.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: c, reason: collision with root package name */
        public static final Map<String, List<i>> f29065c;

        /* renamed from: a, reason: collision with root package name */
        public boolean f29066a = true;

        /* renamed from: b, reason: collision with root package name */
        public Map<String, List<i>> f29067b = f29065c;

        static {
            String property = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(property)) {
                int length = property.length();
                StringBuilder sb2 = new StringBuilder(property.length());
                for (int i10 = 0; i10 < length; i10++) {
                    char charAt = property.charAt(i10);
                    if ((charAt > 31 || charAt == '\t') && charAt < 127) {
                        sb2.append(charAt);
                    } else {
                        sb2.append('?');
                    }
                }
                property = sb2.toString();
            }
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(property)) {
                hashMap.put("User-Agent", Collections.singletonList(new b(property)));
            }
            f29065c = Collections.unmodifiableMap(hashMap);
        }
    }

    /* compiled from: LazyHeaders.java */
    /* loaded from: classes.dex */
    public static final class b implements i {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final String f29068a;

        public b(@NonNull String str) {
            this.f29068a = str;
        }

        @Override // r6.i
        public final String a() {
            return this.f29068a;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f29068a.equals(((b) obj).f29068a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f29068a.hashCode();
        }

        public final String toString() {
            return a0.a.n(new StringBuilder("StringHeaderFactory{value='"), this.f29068a, "'}");
        }
    }

    public j(Map<String, List<i>> map) {
        this.f29063b = Collections.unmodifiableMap(map);
    }

    @Override // r6.h
    public final Map<String, String> a() {
        if (this.f29064c == null) {
            synchronized (this) {
                if (this.f29064c == null) {
                    this.f29064c = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.f29064c;
    }

    public final HashMap b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f29063b.entrySet()) {
            List<i> value = entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            int size = value.size();
            for (int i10 = 0; i10 < size; i10++) {
                String a10 = value.get(i10).a();
                if (!TextUtils.isEmpty(a10)) {
                    sb2.append(a10);
                    if (i10 != value.size() - 1) {
                        sb2.append(',');
                    }
                }
            }
            String sb3 = sb2.toString();
            if (!TextUtils.isEmpty(sb3)) {
                hashMap.put(entry.getKey(), sb3);
            }
        }
        return hashMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f29063b.equals(((j) obj).f29063b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f29063b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f29063b + '}';
    }
}
