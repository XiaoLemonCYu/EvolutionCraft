package xxy.evolutioncraft.entity.player;

import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.AutoRegisterCapability;

@AutoRegisterCapability
public class BodyHealth implements NBTData{
    public static final int MIN = 0;
    public static final int MAX_IM = 5;
    public static final int MAX_UN = 10;
    private float head = MAX_IM;
    private float body= MAX_IM;
    private float right_arm = MAX_UN;
    private float left_arm= MAX_UN;
    private float right_leg= MAX_UN;
    private float left_leg= MAX_UN;

    public float getHead() {
        return head;
    }

    public void setHead(float head) {
        if (head  >= MAX_IM) {
            this.head = MAX_IM;
        }else if (head <= MIN) {
            this.head = MIN;
        }else this.head = head;
    }

    public float getBody() {
        return body;
    }
    public void addHeadHealth(float add) {
        this.setHead(this.getHead()+add);
    }
    public void reduceHeadHealth(float re) {
        this.setHead(this.getHead()-re);
    }

    public void setBody(float body) {
        if (body  >= MAX_IM) {
            this.body = MAX_IM;
        }else if (body <= MIN) {
            this.body = MIN;
        }else this.body = body;
    }
    public void addBodyHealth(float add) {
        this.setBody(this.getBody()+add);
    }
    public void reduceBodyHealth(float re) {
        this.setBody(this.getBody()-re);
    }

    public float getRight_arm() {
        return right_arm;
    }

    public void setRight_arm(float right_arm) {
        if (right_arm  >= MAX_UN) {
            this.right_arm = MAX_UN;
        }else if (right_arm <= MIN) {
            this.right_arm = MIN;
        }else this.right_arm = right_arm;
    }
    public void addRightArmHealth(float add) {
        this.setRight_arm(this.getRight_arm()+add);
    }
    public void reduceRightArmHealth(float re) {
        this.setRight_arm(this.getRight_arm()-re);
    }

    public float getLeft_arm() {
        return left_arm;
    }

    public void setLeft_arm(float left_arm) {
        if (left_arm >= MAX_UN) {
            this.left_arm = MAX_UN;
        }else if (left_arm <= MIN) {
            this.left_arm = MIN;
        }else this.left_arm = left_arm;
    }
    public void addLeftArmHealth(float add) {
        this.setLeft_arm(this.getLeft_arm()+add);
    }
    public void reduceLeftArmHealth(float re) {
        this.setLeft_arm(this.getLeft_arm()-re);
    }

    public float getRight_leg() {
        return right_leg;
    }

    public void setRight_leg(float right_leg) {
        if (right_leg  >= MAX_UN) {
            this.right_leg = MAX_UN;
        }else if (right_leg <= MIN) {
            this.right_leg = MIN;
        }else this.right_leg = right_leg;
    }
    public void addRightLegHealth(float add) {
        this.setRight_leg(this.getRight_leg()+add);
    }
    public void reduceRightLegHealth(float re) {
        this.setRight_leg(this.getRight_leg()-re);
    }

    public float getLeft_leg() {
        return left_leg;
    }

    public void setLeft_leg(float left_leg) {
        if (left_leg  >= MAX_UN) {
            this.left_leg = MAX_UN;
        }else if (left_leg <= MIN) {
            this.left_leg = MIN;
        }else this.left_leg = left_leg;
    }
    public void addLeftLegHealth(float add) {
        this.setLeft_leg(this.getLeft_leg()+add);
    }
    public void reduceLeftLegHealth(float re) {
        this.setLeft_leg(this.getLeft_leg()-re);
    }
    public void getNBTDate(CompoundTag nbt) {
        this.setHead(nbt.getInt("head"));
        this.setBody(nbt.getInt("body"));
        this.setRight_arm(nbt.getInt("right_arm"));
        this.setLeft_arm(nbt.getInt("left_arm"));
        this.setRight_leg(nbt.getInt("right_leg"));
        this.setLeft_leg(nbt.getInt("left_leg"));

    }
    public void setNBTDate(CompoundTag nbt) {
        nbt.putFloat("head",head);
        nbt.putFloat("body",body);
        nbt.putFloat("right_arm",right_arm);
        nbt.putFloat("left_arm",left_arm);
        nbt.putFloat("right_leg",right_leg);
        nbt.putFloat("left_leg",left_leg);
    }


    public void copyFrom(BodyHealth oldStore) {
        this.setHead(oldStore.getHead());
        this.setBody(oldStore.getBody());
        this.setRight_leg(oldStore.getRight_leg());
        this.setLeft_leg(oldStore.getLeft_leg());
        this.setRight_arm(oldStore.getRight_arm());
        this.setLeft_arm(oldStore.getLeft_arm());

    }
    //1是头
    //2身体
    //3左臂
    //4右臂
    //5左腿
    //6右腿
    public float[] arrayIntData() {
        float[] data = {this.head,this.body,this.left_arm,this.right_arm,this.left_leg,this.right_leg};
        return data;
    }

    @Override
    public String toString() {
        return "{"+"head:"+head+" body:"+body+" right_arm:"+right_arm+ " left_arm:"+left_arm+" right_leg:"+left_leg   +" right_arm:"+right_leg+"}";
    }
}
