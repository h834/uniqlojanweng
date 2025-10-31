package androidx.work;

import a7.g;
import com.google.android.gms.common.api.a;
import g5.n;
import g5.u;
import g5.v;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Configuration.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ExecutorService f5977a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final ExecutorService f5978b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final g f5979c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final v f5980d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final n f5981e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final h5.c f5982f;

    /* renamed from: g, reason: collision with root package name */
    public final int f5983g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final int f5984i;

    /* renamed from: j, reason: collision with root package name */
    public final int f5985j;

    /* compiled from: Configuration.kt */
    /* renamed from: androidx.work.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0057a {

        /* renamed from: a, reason: collision with root package name */
        public v f5986a;
    }

    /* compiled from: Configuration.kt */
    /* loaded from: classes.dex */
    public interface b {
        @NotNull
        a b();
    }

    public a(@NotNull C0057a builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f5977a = ac.g.a(false);
        this.f5978b = ac.g.a(true);
        this.f5979c = new g();
        v vVar = builder.f5986a;
        if (vVar == null) {
            String str = v.f14626a;
            vVar = new u();
            Intrinsics.checkNotNullExpressionValue(vVar, "getDefaultWorkerFactory()");
        }
        this.f5980d = vVar;
        this.f5981e = n.f14616a;
        this.f5982f = new h5.c();
        this.f5983g = 4;
        this.h = a.e.API_PRIORITY_OTHER;
        this.f5985j = 20;
        this.f5984i = 8;
    }
}
