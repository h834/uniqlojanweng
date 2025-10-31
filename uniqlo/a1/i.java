package a1;

import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HiddenActivity.kt */
/* loaded from: classes.dex */
public final class i extends ms.j implements Function1<za.i, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f136a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f137b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f136a = hiddenActivity;
        this.f137b = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(za.i iVar) {
        HiddenActivity hiddenActivity = this.f136a;
        za.i iVar2 = iVar;
        try {
            hiddenActivity.f3061b = true;
            hiddenActivity.startIntentSenderForResult(iVar2.f38257a.getIntentSender(), this.f137b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f3060a;
            Intrinsics.c(resultReceiver);
            hiddenActivity.a(resultReceiver, "CREATE_UNKNOWN", "During save password, found UI intent sender failure: " + e10.getMessage());
        }
        return Unit.f21786a;
    }
}
