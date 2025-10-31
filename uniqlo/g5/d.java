package g5;

import android.net.Uri;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.d0;

/* compiled from: Constraints.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final d f14596i;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final m f14597a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14598b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14599c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14600d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14601e;

    /* renamed from: f, reason: collision with root package name */
    public final long f14602f;

    /* renamed from: g, reason: collision with root package name */
    public final long f14603g;

    @NotNull
    public final Set<a> h;

    /* compiled from: Constraints.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Uri f14604a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f14605b;

        public a(boolean z10, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f14604a = uri;
            this.f14605b = z10;
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.a(a.class, cls)) {
                return false;
            }
            Intrinsics.d(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            a aVar = (a) obj;
            if (Intrinsics.a(this.f14604a, aVar.f14604a) && this.f14605b == aVar.f14605b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f14605b) + (this.f14604a.hashCode() * 31);
        }
    }

    static {
        m requiredNetworkType = m.NOT_REQUIRED;
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        f14596i = new d(requiredNetworkType, false, false, false, false, -1L, -1L, d0.f39238a);
    }

    public d(@NotNull m requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, @NotNull Set<a> contentUriTriggers) {
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(contentUriTriggers, "contentUriTriggers");
        this.f14597a = requiredNetworkType;
        this.f14598b = z10;
        this.f14599c = z11;
        this.f14600d = z12;
        this.f14601e = z13;
        this.f14602f = j10;
        this.f14603g = j11;
        this.h = contentUriTriggers;
    }

    public final boolean a() {
        if (!this.h.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.a(d.class, obj.getClass())) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f14598b != dVar.f14598b || this.f14599c != dVar.f14599c || this.f14600d != dVar.f14600d || this.f14601e != dVar.f14601e || this.f14602f != dVar.f14602f || this.f14603g != dVar.f14603g || this.f14597a != dVar.f14597a) {
            return false;
        }
        return Intrinsics.a(this.h, dVar.h);
    }

    public final int hashCode() {
        int hashCode = ((((((((this.f14597a.hashCode() * 31) + (this.f14598b ? 1 : 0)) * 31) + (this.f14599c ? 1 : 0)) * 31) + (this.f14600d ? 1 : 0)) * 31) + (this.f14601e ? 1 : 0)) * 31;
        long j10 = this.f14602f;
        int i10 = (hashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f14603g;
        return this.h.hashCode() + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31);
    }

    @NotNull
    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.f14597a + ", requiresCharging=" + this.f14598b + ", requiresDeviceIdle=" + this.f14599c + ", requiresBatteryNotLow=" + this.f14600d + ", requiresStorageNotLow=" + this.f14601e + ", contentTriggerUpdateDelayMillis=" + this.f14602f + ", contentTriggerMaxDelayMillis=" + this.f14603g + ", contentUriTriggers=" + this.h + ", }";
    }

    public d(@NotNull d other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.f14598b = other.f14598b;
        this.f14599c = other.f14599c;
        this.f14597a = other.f14597a;
        this.f14600d = other.f14600d;
        this.f14601e = other.f14601e;
        this.h = other.h;
        this.f14602f = other.f14602f;
        this.f14603g = other.f14603g;
    }
}
