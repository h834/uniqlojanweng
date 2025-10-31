package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.k;
import androidx.lifecycle.v0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComponentDialog.kt */
/* loaded from: classes.dex */
public class m extends Dialog implements androidx.lifecycle.r, y, q4.e {

    /* renamed from: a, reason: collision with root package name */
    public androidx.lifecycle.t f2045a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final q4.d f2046b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w f2047c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull Context context, int i10) {
        super(context, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(this, "owner");
        this.f2046b = new q4.d(this);
        this.f2047c = new w(new e(this, 1));
    }

    public static void a(m this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(@NotNull View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        b();
        super.addContentView(view, layoutParams);
    }

    public final void b() {
        Window window = getWindow();
        Intrinsics.c(window);
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window!!.decorView");
        v0.a(decorView, this);
        Window window2 = getWindow();
        Intrinsics.c(window2);
        View decorView2 = window2.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView2, "window!!.decorView");
        z.a(decorView2, this);
        Window window3 = getWindow();
        Intrinsics.c(window3);
        View decorView3 = window3.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView3, "window!!.decorView");
        q4.f.a(decorView3, this);
    }

    @Override // androidx.lifecycle.r
    @NotNull
    public final androidx.lifecycle.k getLifecycle() {
        androidx.lifecycle.t tVar = this.f2045a;
        if (tVar == null) {
            androidx.lifecycle.t tVar2 = new androidx.lifecycle.t(this);
            this.f2045a = tVar2;
            return tVar2;
        }
        return tVar;
    }

    @Override // androidx.activity.y
    @NotNull
    public final w getOnBackPressedDispatcher() {
        return this.f2047c;
    }

    @Override // q4.e
    @NotNull
    public final q4.c getSavedStateRegistry() {
        return this.f2046b.f28099b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f2047c.b();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher invoker = getOnBackInvokedDispatcher();
            Intrinsics.checkNotNullExpressionValue(invoker, "onBackInvokedDispatcher");
            w wVar = this.f2047c;
            wVar.getClass();
            Intrinsics.checkNotNullParameter(invoker, "invoker");
            wVar.f2069f = invoker;
            wVar.c(wVar.h);
        }
        this.f2046b.b(bundle);
        androidx.lifecycle.t tVar = this.f2045a;
        if (tVar == null) {
            tVar = new androidx.lifecycle.t(this);
            this.f2045a = tVar;
        }
        tVar.f(k.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    @NotNull
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(onSaveInstanceState, "super.onSaveInstanceState()");
        this.f2046b.c(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        androidx.lifecycle.t tVar = this.f2045a;
        if (tVar == null) {
            tVar = new androidx.lifecycle.t(this);
            this.f2045a = tVar;
        }
        tVar.f(k.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        androidx.lifecycle.t tVar = this.f2045a;
        if (tVar == null) {
            tVar = new androidx.lifecycle.t(this);
            this.f2045a = tVar;
        }
        tVar.f(k.a.ON_DESTROY);
        this.f2045a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        b();
        super.setContentView(i10);
    }

    @Override // android.app.Dialog
    public void setContentView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(@NotNull View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        b();
        super.setContentView(view, layoutParams);
    }
}
