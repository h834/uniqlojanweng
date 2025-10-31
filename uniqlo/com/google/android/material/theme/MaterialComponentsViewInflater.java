package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.d;
import com.google.android.material.button.MaterialButton;
import i.p;
import jd.q;
import nc.a;

/* loaded from: classes2.dex */
public class MaterialComponentsViewInflater extends p {
    @Override // i.p
    @NonNull
    public final d a(@NonNull Context context, AttributeSet attributeSet) {
        return new q(context, attributeSet);
    }

    @Override // i.p
    @NonNull
    public final AppCompatButton b(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // i.p
    @NonNull
    public final AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // i.p
    @NonNull
    public final AppCompatRadioButton d(Context context, AttributeSet attributeSet) {
        return new ad.a(context, attributeSet);
    }

    @Override // i.p
    @NonNull
    public final AppCompatTextView e(Context context, AttributeSet attributeSet) {
        return new kd.a(context, attributeSet);
    }
}
