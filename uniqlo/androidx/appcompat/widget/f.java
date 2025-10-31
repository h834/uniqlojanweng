package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: AppCompatCheckedTextView.java */
/* loaded from: classes.dex */
public final class f extends CheckedTextView {

    /* renamed from: a, reason: collision with root package name */
    public final g f2555a;

    /* renamed from: b, reason: collision with root package name */
    public final e f2556b;

    /* renamed from: c, reason: collision with root package name */
    public final x f2557c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public l f2558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:3:0x0047, B:5:0x004e, B:8:0x0054, B:10:0x0063, B:12:0x0069, B:14:0x006f, B:15:0x007a, B:17:0x0081, B:18:0x0088, B:20:0x008f), top: B:2:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #0 {all -> 0x00a7, blocks: (B:3:0x0047, B:5:0x004e, B:8:0x0054, B:10:0x0063, B:12:0x0069, B:14:0x006f, B:15:0x007a, B:17:0x0081, B:18:0x0088, B:20:0x008f), top: B:2:0x0047 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int i10;
        int i11;
        w0.a(context);
        u0.a(this, getContext());
        x xVar = new x(this);
        this.f2557c = xVar;
        xVar.f(attributeSet, R.attr.checkedTextViewStyle);
        xVar.b();
        e eVar = new e(this);
        this.f2556b = eVar;
        eVar.d(attributeSet, R.attr.checkedTextViewStyle);
        this.f2555a = new g(this);
        Context context2 = getContext();
        int[] iArr = mp.t.L;
        z0 m4 = z0.m(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        v0.e0.l(this, getContext(), iArr, attributeSet, m4.f2766b, R.attr.checkedTextViewStyle);
        boolean z10 = true;
        try {
            if (m4.l(1) && (i11 = m4.i(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(j.a.a(getContext(), i11));
                } catch (Resources.NotFoundException unused) {
                }
                if (!z10 && m4.l(0) && (i10 = m4.i(0, 0)) != 0) {
                    setCheckMarkDrawable(j.a.a(getContext(), i10));
                }
                if (m4.l(2)) {
                    setCheckMarkTintList(m4.b(2));
                }
                if (m4.l(3)) {
                    setCheckMarkTintMode(g0.c(m4.h(3, -1), null));
                }
                m4.n();
                getEmojiTextViewHelper().b(attributeSet, R.attr.checkedTextViewStyle);
            }
            z10 = false;
            if (!z10) {
                setCheckMarkDrawable(j.a.a(getContext(), i10));
            }
            if (m4.l(2)) {
            }
            if (m4.l(3)) {
            }
            m4.n();
            getEmojiTextViewHelper().b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th2) {
            m4.n();
            throw th2;
        }
    }

    @NonNull
    private l getEmojiTextViewHelper() {
        if (this.f2558d == null) {
            this.f2558d = new l(this);
        }
        return this.f2558d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        x xVar = this.f2557c;
        if (xVar != null) {
            xVar.b();
        }
        e eVar = this.f2556b;
        if (eVar != null) {
            eVar.a();
        }
        g gVar = this.f2555a;
        if (gVar != null) {
            gVar.a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return z0.j.a(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f2556b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f2556b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        g gVar = this.f2555a;
        if (gVar != null) {
            return gVar.f2561b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        g gVar = this.f2555a;
        if (gVar != null) {
            return gVar.f2562c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2557c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2557c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(@NonNull EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        ac.g.x(this, editorInfo, onCreateInputConnection);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f2556b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        e eVar = this.f2556b;
        if (eVar != null) {
            eVar.f(i10);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        g gVar = this.f2555a;
        if (gVar != null) {
            if (gVar.f2565f) {
                gVar.f2565f = false;
            } else {
                gVar.f2565f = true;
                gVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        x xVar = this.f2557c;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        x xVar = this.f2557c;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f2556b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f2556b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        g gVar = this.f2555a;
        if (gVar != null) {
            gVar.f2561b = colorStateList;
            gVar.f2563d = true;
            gVar.a();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        g gVar = this.f2555a;
        if (gVar != null) {
            gVar.f2562c = mode;
            gVar.f2564e = true;
            gVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        x xVar = this.f2557c;
        xVar.i(colorStateList);
        xVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        x xVar = this.f2557c;
        xVar.j(mode);
        xVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(@NonNull Context context, int i10) {
        super.setTextAppearance(context, i10);
        x xVar = this.f2557c;
        if (xVar != null) {
            xVar.g(context, i10);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i10) {
        setCheckMarkDrawable(j.a.a(getContext(), i10));
    }
}
