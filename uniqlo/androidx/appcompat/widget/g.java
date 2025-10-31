package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import n0.a;

/* compiled from: AppCompatCheckedTextViewHelper.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final CheckedTextView f2560a;

    /* renamed from: b, reason: collision with root package name */
    public ColorStateList f2561b = null;

    /* renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f2562c = null;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2563d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2564e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2565f;

    public g(@NonNull CheckedTextView checkedTextView) {
        this.f2560a = checkedTextView;
    }

    public final void a() {
        CheckedTextView checkedTextView = this.f2560a;
        Drawable checkMarkDrawable = checkedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f2563d || this.f2564e) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.f2563d) {
                    a.b.h(mutate, this.f2561b);
                }
                if (this.f2564e) {
                    a.b.i(mutate, this.f2562c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(checkedTextView.getDrawableState());
                }
                checkedTextView.setCheckMarkDrawable(mutate);
            }
        }
    }
}
