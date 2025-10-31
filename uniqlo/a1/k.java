package a1;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HiddenActivity.kt */
/* loaded from: classes.dex */
public final class k extends ms.j implements Function1<PendingIntent, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f140a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f141b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f140a = hiddenActivity;
        this.f141b = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(PendingIntent pendingIntent) {
        HiddenActivity hiddenActivity = this.f140a;
        PendingIntent pendingIntent2 = pendingIntent;
        try {
            hiddenActivity.f3061b = true;
            hiddenActivity.startIntentSenderForResult(pendingIntent2.getIntentSender(), this.f141b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f3060a;
            Intrinsics.c(resultReceiver);
            hiddenActivity.a(resultReceiver, "GET_UNKNOWN", "During get sign-in intent, one tap ui intent sender failure: " + e10.getMessage());
        }
        return Unit.f21786a;
    }
}
