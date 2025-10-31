package in;

import com.fastretailing.data.preferences.entity.IqChatSetting;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IqChatSettingFragment.kt */
/* loaded from: classes2.dex */
public final class h extends ms.j implements Function1<IqChatSetting, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gp.l f17119a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ uj.e f17120b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(gp.l lVar, uj.e eVar) {
        super(1);
        this.f17119a = lVar;
        this.f17120b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(IqChatSetting iqChatSetting) {
        boolean z10;
        IqChatSetting setting = iqChatSetting;
        Intrinsics.checkNotNullParameter(setting, "setting");
        for (uj.d dVar : uj.d.values()) {
            if (dVar.getSetting() == setting) {
                z10 = true;
            } else {
                z10 = false;
            }
            dVar.setSelected(z10);
            this.f17119a.q(new i(this.f17120b, dVar));
        }
        return Unit.f21786a;
    }
}
