package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import l0.k;
import nd.d;

/* loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    public SwitchPreferenceCompat(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.switchPreferenceCompatStyle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.u, R.attr.switchPreferenceCompatStyle, 0);
        k.e(obtainStyledAttributes, 7, 0);
        k.e(obtainStyledAttributes, 6, 1);
        k.e(obtainStyledAttributes, 9, 3);
        k.e(obtainStyledAttributes, 8, 4);
        obtainStyledAttributes.getBoolean(5, obtainStyledAttributes.getBoolean(2, false));
        obtainStyledAttributes.recycle();
    }
}
