package cl;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewWebLoginViewModel.kt */
/* loaded from: classes2.dex */
public final class q extends ms.j implements Function1<Uri, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f7531a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(b0 b0Var) {
        super(1);
        this.f7531a = b0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Uri uri) {
        Uri loginUri = uri;
        Intrinsics.checkNotNullParameter(loginUri, "loginUri");
        this.f7531a.B.s(loginUri.toString());
        return Unit.f21786a;
    }
}
