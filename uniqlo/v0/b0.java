package v0;

import android.text.TextUtils;
import android.view.View;
import com.uniqlo.sg.catalogue.R;
import v0.e0;

/* compiled from: ViewCompat.java */
/* loaded from: classes.dex */
public final class b0 extends e0.b<CharSequence> {
    public b0() {
        super(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    @Override // v0.e0.b
    public final CharSequence b(View view) {
        return e0.m.b(view);
    }

    @Override // v0.e0.b
    public final void c(View view, CharSequence charSequence) {
        e0.m.h(view, charSequence);
    }

    @Override // v0.e0.b
    public final boolean f(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }
}
