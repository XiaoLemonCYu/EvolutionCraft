package xxy.evolutioncraft.entity.player;

import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.AutoRegisterCapability;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@AutoRegisterCapability
public class PlayerDiseaseManager implements NBTData{
    public static final int SIZE = 8;
    public static final int ADD = 4;
    public static final String[] PART = {"head","body","la","ra","ll","rl"};
    private Map<String, Pair<byte[],int[]>> disease = new ConcurrentHashMap<>(6);


    public PlayerDiseaseManager() {
        for (String s: PART) {
            disease.put(s,Pair.of(new byte[PlayerDiseaseManager.SIZE],new int[PlayerDiseaseManager.SIZE]));
        }
    }

    //private int time
    @Override
    public void getNBTDate(CompoundTag nbt) {
        disease.put("head",Pair.of(nbt.getByteArray("disease_head"),nbt.getIntArray("disease_head_time")));
        disease.put("body",Pair.of(nbt.getByteArray("disease_body"),nbt.getIntArray("disease_body_time")));
        disease.put("la",Pair.of(nbt.getByteArray("disease_la"),nbt.getIntArray("disease_la_time")));
        disease.put("ra",Pair.of(nbt.getByteArray("disease_ra"),nbt.getIntArray("disease_ra_time")));
        disease.put("ll",Pair.of(nbt.getByteArray("disease_ll"),nbt.getIntArray("disease_ll_time")));
        disease.put("rl",Pair.of(nbt.getByteArray("disease_rl"),nbt.getIntArray("disease_rl_time")));
    }

    @Override
    public void setNBTDate(CompoundTag nbt) {
        for (String p:disease.keySet()
             ) {
            String disease_part = "disease_"+p;
            String time = "disease_"+p+"_time";
            Pair pair = disease.get(p);
            nbt.putByteArray(disease_part, (byte[]) pair.getLeft());
            nbt.putIntArray(time, (int[]) pair.getRight());
        }
    }

    public Map<String, Pair<byte[], int[]>> getDisease() {
        return disease;
    }

    public void setDisease(Map<String, Pair<byte[], int[]>> disease) {
        this.disease = disease;
    }
    //1是头
    //2身体
    //3左臂
    //4右臂
    //5左腿
    //6右腿

    public void add(Enum e,int time,String part) {
        if(e instanceof CompleteDisease) {
            CompleteDisease completeDisease = (CompleteDisease) e;
            for (String s1:disease.keySet()) {
                if (part == s1) {
                    Pair<byte[],int[]> pair = disease.get(s1);
                    byte[] part_disease = pair.getLeft();
                    int[] part_time = pair.getRight();
                    Pair<byte[],int[]> pair1;
                    for (int i = 0;i<part_disease.length;i++) {
                        if (part_disease[i] == 0) {
                            part_disease[i] = (byte) ((CompleteDisease) e).id;
                            part_time[i] = time;
                            pair1 = Pair.of(part_disease,part_time);
                            this.disease.replace(s1,pair1);
                            break;
                        }else if (i == part_disease.length-1) {
                            part_disease = Arrays.copyOf(part_disease,part_disease.length+ADD);
                            part_time = Arrays.copyOf(part_time,part_time.length+ADD);
                            part_disease[i+1] = (byte) ((CompleteDisease) e).id;
                            part_time[i+1] = time;
                            pair1 = Pair.of(part_disease,part_time);
                            this.disease.replace(s1,pair1);
                        }else if (part_disease[i] == ((CompleteDisease) e).id) {
                            part_time[i] += time;
                            Pair pair2 = Pair.of(part_disease,part_time);
                            this.disease.replace(s1,pair2);
                            break;
                        }
                    }
                }
            }
        }else {
            throw new IllegalArgumentException("Enum must be CompleteDisease" );
        }
    }



    public enum Symptom {
        BLEEDING(1),//流血
        PAIN(2),//疼痛
        SICKNESS(3), //呕吐
        DIARRHEA(4),//腹泻
        FEVER(5);


        private int id;
        Symptom(int id) {
            this.id = id;
        }
        public static Symptom fromId(int id) {
            for (Symptom symptom : values()) {
                if (symptom.id == id) {
                    return symptom;
                }
            }
            throw new IllegalArgumentException("Unknown disease id " + id);
        }
        public static int fromSymptom(Symptom symptom) {
            for (Symptom s:values()) {
                if (s.id == symptom.id) {
                    return s.id;
                }
            }
            throw new IllegalArgumentException("Unknown disease ");
        }
    }
    public enum CompleteDisease {
        FLU(1,false),
        DIZZY(2,false), //头晕
        INFECT(3,true), //感染
        FRACTURE(4,true),//骨折
        INFLAMMATION(5,true),//发炎
        HURT(6,true);

        private int id;
        private boolean visible;
        private boolean link = false;
        private Symptom[] symptoms;
        private boolean isDeteriorate;
        CompleteDisease(int id,boolean visible) {
            this.id = id;
            this.visible = visible;
        }
        CompleteDisease(int id,boolean visible,@Nullable Symptom[] symptoms) {
            this.link = true;
            if (symptoms != null) {
                this.symptoms = symptoms;
            }
        }

        CompleteDisease(int id,boolean visible,boolean isDeteriorate ,int deteriorateTime) {
            this.link = true;
            if (symptoms != null) {
                this.symptoms = symptoms;
            }
        }

        public static CompleteDisease fromId(int id) {
            for (CompleteDisease completeDisease : values()) {
                if (completeDisease.id == id) {
                    return completeDisease;
                }
            }
            throw new IllegalArgumentException("Unknown disease id :" + id);
        }
        public static int fromCompleteDisease(CompleteDisease c) {
            for (CompleteDisease completeDisease:values()) {
                if (completeDisease.id == c.id) {
                    return c.id;
                }
            }
            throw new IllegalArgumentException("Unknown disease ");
        }

        public boolean isVisible() {
            return visible;
        }
    }
}
