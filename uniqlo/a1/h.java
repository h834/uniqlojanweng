package a1;

import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HiddenActivity.kt */
/* loaded from: classes.dex */
public final class h extends ms.j implements Function1<za.c, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f134a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f135b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f134a = hiddenActivity;
        this.f135b = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(za.c cVar) {
        HiddenActivity hiddenActivity = this.f134a;
        za.c cVar2 = cVar;
        try {
            hiddenActivity.f3061b = true;
            hiddenActivity.startIntentSenderForResult(cVar2.f38245a.getIntentSender(), this.f135b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f3060a;
            Intrinsics.c(resultReceiver);
            hiddenActivity.a(resultReceiver, "GET_UNKNOWN", "During begin sign in, one tap ui intent sender failure: " + e10.getMessage());
        }
        return Unit.f21786a;
    }
}
