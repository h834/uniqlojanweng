package in;

import com.fastretailing.data.preferences.entity.VideoSetting;
import in.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoSettingFragment.kt */
/* loaded from: classes2.dex */
public final class w extends ms.j implements Function1<uj.p, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f17153a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(v vVar) {
        super(1);
        this.f17153a = vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(uj.p pVar) {
        uj.p pVar2 = pVar;
        Intrinsics.c(pVar2);
        v.a aVar = v.f17145m0;
        v vVar = this.f17153a;
        uj.q qVar = vVar.f17148h0;
        if (qVar != null) {
            VideoSetting videoSetting = pVar2.getSetting();
            Intrinsics.checkNotNullParameter(videoSetting, "videoSetting");
            qVar.f32661d.x(videoSetting);
            q8.w wVar = vVar.g0;
            if (wVar != null) {
                xq.b m4 = wVar.R(pVar2.getSetting()).k(vq.b.a()).f(new l7.c(7, pVar2, vVar)).m();
                Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                or.a.a(m4, vVar.f17150j0);
                return Unit.f21786a;
            }
            Intrinsics.k("commonPreferencesDataManager");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
