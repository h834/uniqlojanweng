package cl;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewWebLoginViewModel.kt */
/* loaded from: classes2.dex */
public final class s extends ms.j implements Function1<Uri, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f7533a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(b0 b0Var) {
        super(1);
        this.f7533a = b0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Uri uri) {
        Uri uri2 = uri;
        Intrinsics.checkNotNullParameter(uri2, "uri");
        b0 b0Var = this.f7533a;
        b0Var.getClass();
        Intrinsics.c(uri2);
        b0Var.G(uri2, new r(b0Var));
        return Unit.f21786a;
    }
}
