package i1;

import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: TextViewBindingAdapter.java */
/* loaded from: classes.dex */
public final class i {

    /* compiled from: TextViewBindingAdapter.java */
    /* loaded from: classes.dex */
    public interface a {
        void a();
    }

    /* compiled from: TextViewBindingAdapter.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    /* compiled from: TextViewBindingAdapter.java */
    /* loaded from: classes.dex */
    public interface c {
        void onTextChanged(CharSequence charSequence, int i10, int i11, int i12);
    }

    public static String a(EditText editText) {
        return editText.getText().toString();
    }

    public static void b(TextView textView, Drawable drawable) {
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        textView.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], drawable, compoundDrawablesRelative[3]);
    }

    public static void c(TextView textView, CharSequence charSequence) {
        boolean z10;
        boolean z11;
        CharSequence text = textView.getText();
        if (charSequence != text) {
            if (charSequence != null || text.length() != 0) {
                if (charSequence instanceof Spanned) {
                    if (charSequence.equals(text)) {
                        return;
                    }
                } else {
                    boolean z12 = true;
                    if (charSequence == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (text == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z10 == z11) {
                        if (charSequence != null) {
                            int length = charSequence.length();
                            if (length == text.length()) {
                                for (int i10 = 0; i10 < length; i10++) {
                                    if (charSequence.charAt(i10) != text.charAt(i10)) {
                                        break;
                                    }
                                }
                            }
                        }
                        z12 = false;
                    }
                    if (!z12) {
                        return;
                    }
                }
                textView.setText(charSequence);
            }
        }
    }

    public static void d(EditText editText, c cVar, h1.h hVar) {
        TextWatcher hVar2;
        if (cVar == null && hVar == null) {
            hVar2 = null;
        } else {
            hVar2 = new h(cVar, hVar);
        }
        int i10 = f.f16749a;
        Object tag = editText.getTag(R.id.textWatcher);
        editText.setTag(R.id.textWatcher, hVar2);
        TextWatcher textWatcher = (TextWatcher) tag;
        if (textWatcher != null) {
            editText.removeTextChangedListener(textWatcher);
        }
        if (hVar2 != null) {
            editText.addTextChangedListener(hVar2);
        }
    }
}
