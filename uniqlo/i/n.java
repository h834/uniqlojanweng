package i;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import i.r;
import m.a;

/* compiled from: AppCompatDialog.java */
/* loaded from: classes.dex */
public class n extends androidx.activity.m implements d {

    /* renamed from: d, reason: collision with root package name */
    public g f16669d;

    /* renamed from: e, reason: collision with root package name */
    public final m f16670e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n(@NonNull Context context, int i10) {
        super(context, r2);
        int i11;
        if (i10 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i11 = typedValue.resourceId;
        } else {
            i11 = i10;
        }
        this.f16670e = new m(this);
        f c10 = c();
        if (i10 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i10 = typedValue2.resourceId;
        }
        ((g) c10).f16608c0 = i10;
        c10.o();
    }

    @Override // androidx.activity.m, android.app.Dialog
    public final void addContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        c().c(view, layoutParams);
    }

    @NonNull
    public final f c() {
        if (this.f16669d == null) {
            r.a aVar = f.f16593a;
            this.f16669d = new g(getContext(), getWindow(), this, this);
        }
        return this.f16669d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        c().p();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        m mVar = this.f16670e;
        if (mVar == null) {
            return false;
        }
        return mVar.superDispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final <T extends View> T findViewById(int i10) {
        return (T) c().e(i10);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        c().l();
    }

    @Override // androidx.activity.m, android.app.Dialog
    public void onCreate(Bundle bundle) {
        c().k();
        super.onCreate(bundle);
        c().o();
    }

    @Override // androidx.activity.m, android.app.Dialog
    public final void onStop() {
        super.onStop();
        c().u();
    }

    @Override // i.d
    public final m.a onWindowStartingSupportActionMode(a.InterfaceC0305a interfaceC0305a) {
        return null;
    }

    @Override // androidx.activity.m, android.app.Dialog
    public void setContentView(int i10) {
        c().x(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        c().C(charSequence);
    }

    @Override // androidx.activity.m, android.app.Dialog
    public void setContentView(@NonNull View view) {
        c().y(view);
    }

    @Override // androidx.activity.m, android.app.Dialog
    public void setContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        c().z(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i10) {
        super.setTitle(i10);
        c().C(getContext().getString(i10));
    }

    @Override // i.d
    public final void onSupportActionModeFinished(m.a aVar) {
    }

    @Override // i.d
    public final void onSupportActionModeStarted(m.a aVar) {
    }
}
