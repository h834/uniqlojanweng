package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import com.uniqlo.sg.catalogue.R;
import l0.k;
import nd.d;

/* loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* renamed from: p, reason: collision with root package name */
    public final CharSequence[] f5405p;

    /* renamed from: q, reason: collision with root package name */
    public final String f5406q;

    /* loaded from: classes.dex */
    public static final class a implements Preference.a<ListPreference> {

        /* renamed from: a, reason: collision with root package name */
        public static a f5407a;

        @Override // androidx.preference.Preference.a
        public final CharSequence a(@NonNull ListPreference listPreference) {
            ListPreference listPreference2 = listPreference;
            listPreference2.getClass();
            if (!TextUtils.isEmpty(null)) {
                return null;
            }
            return listPreference2.f5408a.getString(R.string.not_set);
        }
    }

    public ListPreference(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f24373f, i10, 0);
        CharSequence[] textArray = obtainStyledAttributes.getTextArray(2);
        this.f5405p = textArray == null ? obtainStyledAttributes.getTextArray(0) : textArray;
        if (obtainStyledAttributes.getTextArray(3) == null) {
            obtainStyledAttributes.getTextArray(1);
        }
        if (obtainStyledAttributes.getBoolean(4, obtainStyledAttributes.getBoolean(4, false))) {
            if (a.f5407a == null) {
                a.f5407a = new a();
            }
            this.f5414i = a.f5407a;
            e();
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, d.f24375p, i10, 0);
        this.f5406q = k.e(obtainStyledAttributes2, 33, 7);
        obtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final CharSequence d() {
        Preference.a aVar = this.f5414i;
        if (aVar != null) {
            return aVar.a(this);
        }
        CharSequence i10 = i();
        CharSequence d5 = super.d();
        String str = this.f5406q;
        if (str == null) {
            return d5;
        }
        Object[] objArr = new Object[1];
        if (i10 == null) {
            i10 = "";
        }
        objArr[0] = i10;
        String format = String.format(str, objArr);
        if (TextUtils.equals(format, d5)) {
            return d5;
        }
        Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
        return format;
    }

    @Override // androidx.preference.Preference
    public final Object h(@NonNull TypedArray typedArray, int i10) {
        return typedArray.getString(i10);
    }

    public final CharSequence i() {
        return null;
    }

    public ListPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }
}
