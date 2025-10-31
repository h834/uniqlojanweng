package t9;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import o9.k;
import org.jetbrains.annotations.NotNull;

/* compiled from: CafisErrorDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class b extends k {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f31569x0 = 0;

    /* compiled from: CafisErrorDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @NotNull
        public static b a(String str) {
            b bVar = new b();
            Bundle bundle = new Bundle(1);
            bundle.putString("message", str);
            bVar.k0(bundle);
            return bVar;
        }
    }

    /* compiled from: CafisErrorDialogFragment.kt */
    /* renamed from: t9.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0443b extends j implements Function0<Unit> {
        public C0443b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("https://faq.uniqlo.com/articles/FAQ/100006286/?l=ja&c=category_uq%3AUQ_C3_9&fs=Search&pn=1"));
            b.this.q0(intent);
            return Unit.f21786a;
        }
    }

    public final String G0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("message");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        if (Intrinsics.a(G0(), x().getString(R.string.text_uqpay_error_3d_secure_required))) {
            return E0(R.string.text_uqpay_error_title, G0(), R.string.text_collapse_options, R.string.text_details, o9.j.f25738a, new C0443b(), true);
        }
        return k.C0(this, G0());
    }
}
