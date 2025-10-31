package in;

import com.fastretailing.data.preferences.entity.VideoSetting;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoSettingFragment.kt */
/* loaded from: classes2.dex */
public final class x extends ms.j implements Function1<VideoSetting, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gp.l f17154a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ uj.q f17155b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(gp.l lVar, uj.q qVar) {
        super(1);
        this.f17154a = lVar;
        this.f17155b = qVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(VideoSetting videoSetting) {
        boolean z10;
        VideoSetting setting = videoSetting;
        Intrinsics.checkNotNullParameter(setting, "setting");
        for (uj.p pVar : uj.p.values()) {
            if (pVar.getSetting() == setting) {
                z10 = true;
            } else {
                z10 = false;
            }
            pVar.setSelected(z10);
            this.f17154a.q(new y(this.f17155b, pVar));
        }
        return Unit.f21786a;
    }
}
