package v0;

import android.view.View;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import v0.e0;

/* compiled from: ViewCompat.java */
/* loaded from: classes.dex */
public final class a0 extends e0.b<Boolean> {
    public a0() {
        super(R.id.tag_screen_reader_focusable, Boolean.class, 0, 28);
    }

    @Override // v0.e0.b
    public final Boolean b(@NonNull View view) {
        return Boolean.valueOf(e0.m.d(view));
    }

    @Override // v0.e0.b
    public final void c(@NonNull View view, Boolean bool) {
        e0.m.i(view, bool.booleanValue());
    }

    @Override // v0.e0.b
    public final boolean f(Boolean bool, Boolean bool2) {
        return !e0.b.a(bool, bool2);
    }
}
