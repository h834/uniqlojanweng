package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ArrayAdapter;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* loaded from: classes.dex */
public class DropDownPreference extends ListPreference {

    /* renamed from: r, reason: collision with root package name */
    public final ArrayAdapter f5403r;

    public DropDownPreference(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.dropdownPreferenceStyle);
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item);
        this.f5403r = arrayAdapter;
        arrayAdapter.clear();
        CharSequence[] charSequenceArr = this.f5405p;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                arrayAdapter.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void e() {
        ArrayAdapter arrayAdapter = this.f5403r;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }
}
