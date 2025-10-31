package rk;

import com.fastretailing.data.preferences.entity.VideoSetting;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class n0 extends ms.j implements Function1<VideoSetting, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public static final n0 f29783a = new n0();

    public n0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(VideoSetting videoSetting) {
        VideoSetting preferences = videoSetting;
        Intrinsics.checkNotNullParameter(preferences, "it");
        dn.g gVar = dn.g.f12149c;
        Intrinsics.checkNotNullParameter(preferences, "setting");
        dn.g gVar2 = dn.g.f12149c;
        gVar2.getClass();
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        gVar2.f12150a = preferences;
        return Unit.f21786a;
    }
}
