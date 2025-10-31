package xm;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WebViewModel.kt */
/* loaded from: classes2.dex */
public final class s extends ms.j implements Function1<Uri, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f36253a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(m mVar) {
        super(1);
        this.f36253a = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Uri uri) {
        Uri redirectUri = uri;
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        m mVar = this.f36253a;
        mVar.G(redirectUri, new r(mVar));
        return Unit.f21786a;
    }
}
