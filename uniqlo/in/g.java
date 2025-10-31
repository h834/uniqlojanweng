package in;

import com.fastretailing.data.preferences.entity.IqChatSetting;
import in.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IqChatSettingFragment.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function1<uj.d, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f17118a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar) {
        super(1);
        this.f17118a = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(uj.d dVar) {
        uj.d dVar2 = dVar;
        Intrinsics.c(dVar2);
        f.a aVar = f.f17111l0;
        f fVar = this.f17118a;
        uj.e eVar = fVar.f17114h0;
        if (eVar != null) {
            IqChatSetting iqChatSetting = dVar2.getSetting();
            Intrinsics.checkNotNullParameter(iqChatSetting, "iqChatSetting");
            eVar.f32643d.u(iqChatSetting);
            q8.w wVar = fVar.g0;
            if (wVar != null) {
                xq.b m4 = wVar.S(dVar2.getSetting()).k(vq.b.a()).f(new l7.c(6, dVar2, fVar)).m();
                Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                or.a.a(m4, fVar.f17116j0);
                return Unit.f21786a;
            }
            Intrinsics.k("commonPreferencesDataManager");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
