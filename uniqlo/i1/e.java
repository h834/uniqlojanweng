package i1;

import android.widget.CheckBox;
import android.widget.CompoundButton;

/* compiled from: CompoundButtonBindingAdapter.java */
/* loaded from: classes.dex */
public final class e {
    public static void a(CompoundButton compoundButton, boolean z10) {
        if (compoundButton.isChecked() != z10) {
            compoundButton.setChecked(z10);
        }
    }

    public static void b(CheckBox checkBox, mj.b bVar, h1.h hVar) {
        if (hVar == null) {
            checkBox.setOnCheckedChangeListener(bVar);
        } else {
            checkBox.setOnCheckedChangeListener(new d(bVar, hVar));
        }
    }
}
