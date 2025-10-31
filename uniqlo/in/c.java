package in;

import an.o1;
import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: AppSettingFragment.kt */
/* loaded from: classes2.dex */
public final class c extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f17107a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar) {
        super(1);
        this.f17107a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        a aVar = this.f17107a;
        intent.putExtra("android.provider.extra.APP_PACKAGE", aVar.g0().getPackageName());
        aVar.g0().startActivity(intent);
        return Unit.f21786a;
    }
}
