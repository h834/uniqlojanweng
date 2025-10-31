package in;

import an.o1;
import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: NotificationSettingFragment.kt */
/* loaded from: classes2.dex */
public final class o extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f17136a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(l lVar) {
        super(1);
        this.f17136a = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        l lVar = this.f17136a;
        intent.putExtra("android.provider.extra.APP_PACKAGE", lVar.g0().getPackageName());
        lVar.g0().startActivity(intent);
        return Unit.f21786a;
    }
}
