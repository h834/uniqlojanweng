package je;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
/* loaded from: classes2.dex */
public interface a {

    /* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    /* renamed from: je.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0258a {
        void a(@NonNull Set<String> set);
    }

    /* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    /* loaded from: classes2.dex */
    public interface b {
        void a(int i10, Bundle bundle);
    }

    /* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public String f17997a;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public String f17998b;

        /* renamed from: c, reason: collision with root package name */
        public Object f17999c;

        /* renamed from: d, reason: collision with root package name */
        public String f18000d;

        /* renamed from: e, reason: collision with root package name */
        public long f18001e;

        /* renamed from: f, reason: collision with root package name */
        public String f18002f;

        /* renamed from: g, reason: collision with root package name */
        public Bundle f18003g;
        public String h;

        /* renamed from: i, reason: collision with root package name */
        public Bundle f18004i;

        /* renamed from: j, reason: collision with root package name */
        public long f18005j;

        /* renamed from: k, reason: collision with root package name */
        public String f18006k;

        /* renamed from: l, reason: collision with root package name */
        public Bundle f18007l;

        /* renamed from: m, reason: collision with root package name */
        public long f18008m;

        /* renamed from: n, reason: collision with root package name */
        public boolean f18009n;

        /* renamed from: o, reason: collision with root package name */
        public long f18010o;
    }

    void a(@NonNull String str, @NonNull String str2);

    @NonNull
    Map<String, Object> b(boolean z10);

    void c(@NonNull String str, @NonNull String str2, Bundle bundle);

    int d(@NonNull String str);

    InterfaceC0258a e(@NonNull String str, @NonNull b bVar);

    void f(@NonNull c cVar);

    void g(@NonNull String str);

    @NonNull
    List h(@NonNull String str);
}
