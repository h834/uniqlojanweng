package xm;

import an.o1;
import android.net.Uri;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewModel.kt */
/* loaded from: classes2.dex */
public class m extends rj.d {
    public y7.a A;

    @NotNull
    public final h1.o<String> B;

    @NotNull
    public final h1.o<String> C;

    @NotNull
    public final h1.n D;

    @NotNull
    public final h1.n E;

    @NotNull
    public final h1.n F;

    @NotNull
    public final LinkedHashMap G;

    @NotNull
    public final tr.b<o1> H;

    @NotNull
    public final tr.b<o1> I;

    @NotNull
    public final tr.b<o1> J;

    @NotNull
    public final tr.b<o1> K;

    @NotNull
    public final tr.b<o1> L;

    @NotNull
    public final tr.b<Uri> M;

    @NotNull
    public final tr.b<Pair<String, String>> N;

    @NotNull
    public final tr.b<String> O;

    @NotNull
    public final tr.b<o1> P;

    @NotNull
    public final ym.a Q;

    @NotNull
    public final tr.b<String> R;
    public String S;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final cl.a f36245x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final i f36246y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final vk.b f36247z;

    /* compiled from: WebViewModel.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a(Uri uri, @NotNull LinkedHashMap linkedHashMap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull cl.a useCase, @NotNull i webBrowserUseCase, @NotNull vk.b iqUseCase) {
        super(useCase, iqUseCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(webBrowserUseCase, "webBrowserUseCase");
        Intrinsics.checkNotNullParameter(iqUseCase, "iqUseCase");
        this.f36245x = useCase;
        this.f36246y = webBrowserUseCase;
        this.f36247z = iqUseCase;
        this.B = new h1.o<>();
        this.C = new h1.o<>();
        this.D = new h1.n(false);
        this.E = new h1.n(false);
        this.F = new h1.n(false);
        this.G = new LinkedHashMap();
        this.H = androidx.activity.b.l("create(...)");
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        tr.b<o1> bVar = new tr.b<>();
        Intrinsics.checkNotNullExpressionValue(bVar, "create(...)");
        this.K = bVar;
        this.L = androidx.activity.b.l("create(...)");
        this.M = androidx.activity.b.l("create(...)");
        this.N = androidx.activity.b.l("create(...)");
        this.O = androidx.activity.b.l("create(...)");
        this.P = androidx.activity.b.l("create(...)");
        this.Q = new ym.a(null);
        this.R = androidx.activity.b.l("create(...)");
    }

    public final void G(@NotNull Uri uri, @NotNull a listener) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.G.put(uri, listener);
    }

    public final void H(String str) {
        this.B.s(str);
    }
}
