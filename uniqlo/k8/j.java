package k8;

import a2.p;
import com.fastretailing.data.message.entity.Message;
import hr.a0;
import java.util.List;
import jj.jq;
import kotlin.jvm.internal.Intrinsics;
import l7.r;
import org.jetbrains.annotations.NotNull;
import q8.w;
import w7.s;
import w7.x;
import zr.b0;

/* compiled from: MessageDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class j<MessageT> implements a<MessageT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final l f20634a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k f20635b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w f20636c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final x<MessageT, Message> f20637d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final a8.d f20638e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final a8.f f20639f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final tr.a<MessageT> f20640g;

    @NotNull
    public final tr.a<MessageT> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f20641i;

    public j(@NotNull x messageMapper, @NotNull a8.d deviceNameProvider, @NotNull a8.f devicesDataManager, @NotNull k local, @NotNull l remote, @NotNull w commonPreferencesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(messageMapper, "messageMapper");
        Intrinsics.checkNotNullParameter(deviceNameProvider, "deviceNameProvider");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f20634a = remote;
        this.f20635b = local;
        this.f20636c = commonPreferencesDataManager;
        this.f20637d = messageMapper;
        this.f20638e = deviceNameProvider;
        this.f20639f = devicesDataManager;
        tr.a<MessageT> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f20640g = D;
        tr.a<MessageT> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.h = D2;
        this.f20641i = androidx.activity.b.l("create(...)");
    }

    @Override // k8.a
    @NotNull
    public final dr.h C0(@NotNull String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        dr.h hVar = new dr.h(new r(3, this, messageId));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // k8.a
    @NotNull
    public final a0 D0() {
        tr.a<MessageT> aVar = this.h;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // k8.a
    @NotNull
    public final dr.r E0(@NotNull String deviceHash, @NotNull String deviceToken, boolean z10) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        return s.a(this.f20634a.a(deviceHash, this.f20638e.a(), deviceToken), this.f20639f, z10, new i(this, deviceHash, deviceToken));
    }

    @Override // k8.a
    @NotNull
    public final a0 F0() {
        tr.a<MessageT> aVar = this.f20640g;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // k8.a
    @NotNull
    public final dr.r G0(@NotNull String imageRatio, boolean z10) {
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        ir.h b9 = this.f20634a.b(null, imageRatio, null, 1);
        b bVar = new b(this);
        b9.getClass();
        return s.a(ag.x.d(new ir.f(b9, bVar), "ignoreElement(...)"), this.f20639f, z10, new c(this, z10, imageRatio));
    }

    @Override // k8.a
    public final void H0(@NotNull String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f20641i.c(body);
    }

    @Override // k8.a
    @NotNull
    public final a0 I0() {
        tr.b<String> bVar = this.f20641i;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // k8.a
    @NotNull
    public final dr.r J0(String str, Integer num, Integer num2, boolean z10, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        w wVar = this.f20636c;
        ir.k s12 = wVar.H();
        ir.k s22 = wVar.p0();
        Intrinsics.checkNotNullParameter(s12, "s1");
        Intrinsics.checkNotNullParameter(s22, "s2");
        wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
        Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
        return s.a(ag.x.d(new ir.f(new ir.h(new ir.n(m4, new e(num, str)), new f(this, str, num, num2, imageRatio)), new g(this)), "ignoreElement(...)"), this.f20639f, z10, new h(this, str, num, num2, imageRatio));
    }

    @Override // k8.a
    @NotNull
    public final ir.m T() {
        List<String> a10 = this.f20635b.a();
        if (a10 == null) {
            a10 = b0.f39229a;
        }
        ir.m f10 = wq.p.f(a10);
        Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
        return f10;
    }
}
