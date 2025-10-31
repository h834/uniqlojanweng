package cl;

import android.net.Uri;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xm.m;

/* compiled from: NewWebLoginViewModel.kt */
/* loaded from: classes2.dex */
public final class r implements m.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f7532a;

    public r(b0 b0Var) {
        this.f7532a = b0Var;
    }

    @Override // xm.m.a
    public final void a(Uri uri, @NotNull LinkedHashMap queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        this.f7532a.T.g1(queryMap);
    }
}
