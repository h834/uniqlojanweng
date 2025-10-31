package com.fastretailing.data.common.entity.local;

import io.objectbox.converter.PropertyConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.m;
import kotlin.text.r;
import zr.z;

/* compiled from: CommonConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class IntListConverter implements PropertyConverter<List<? extends Integer>, String> {
    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(List<? extends Integer> list) {
        return convertToDatabaseValue2((List<Integer>) list);
    }

    /* renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(List<Integer> list) {
        if (list != null) {
            return z.z(list, ",", null, null, null, 62);
        }
        return null;
    }

    @Override // io.objectbox.converter.PropertyConverter
    public List<Integer> convertToEntityProperty(String str) {
        List L;
        if (str == null || (L = r.L(str, new String[]{","})) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = L.iterator();
        while (it.hasNext()) {
            Integer f10 = m.f((String) it.next());
            if (f10 != null) {
                arrayList.add(f10);
            }
        }
        return arrayList;
    }
}
