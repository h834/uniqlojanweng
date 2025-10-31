package pg;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ConfigurationConstants.java */
/* loaded from: classes2.dex */
public final class f extends androidx.datastore.preferences.protobuf.f {

    /* renamed from: b, reason: collision with root package name */
    public static f f27472b;

    /* renamed from: c, reason: collision with root package name */
    public static final Map<Long, String> f27473c = Collections.unmodifiableMap(new a());

    /* compiled from: ConfigurationConstants.java */
    /* loaded from: classes2.dex */
    public class a extends HashMap<Long, String> {
        public a() {
            put(461L, "FIREPERF_AUTOPUSH");
            put(462L, "FIREPERF");
            put(675L, "FIREPERF_INTERNAL_LOW");
            put(676L, "FIREPERF_INTERNAL_HIGH");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final String a() {
        return "com.google.firebase.perf.LogSourceName";
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final String c() {
        return "fpr_log_source";
    }
}
