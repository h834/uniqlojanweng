package com.fastretailing.data.inventory.entity;

import java.util.Map;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Inventory.kt */
@Metadata
/* loaded from: classes.dex */
public final class Inventory {

    @b("result")
    private final Map<String, EcInventory> result;

    @b("status")
    private final String status;

    public Inventory(String str, Map<String, EcInventory> map) {
        this.status = str;
        this.result = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Inventory copy$default(Inventory inventory, String str, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = inventory.status;
        }
        if ((i10 & 2) != 0) {
            map = inventory.result;
        }
        return inventory.copy(str, map);
    }

    public final String component1() {
        return this.status;
    }

    public final Map<String, EcInventory> component2() {
        return this.result;
    }

    @NotNull
    public final Inventory copy(String str, Map<String, EcInventory> map) {
        return new Inventory(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Inventory)) {
            return false;
        }
        Inventory inventory = (Inventory) obj;
        if (Intrinsics.a(this.status, inventory.status) && Intrinsics.a(this.result, inventory.result)) {
            return true;
        }
        return false;
    }

    public final Map<String, EcInventory> getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Map<String, EcInventory> map = this.result;
        if (map != null) {
            i10 = map.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "Inventory(status=" + this.status + ", result=" + this.result + ')';
    }
}
